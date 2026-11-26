package mx.com.alfirkti.sigcilat.faena;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import mx.com.alfirkti.sigcilat.Ciudadano.CiudadanoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FaenaService {

    private final FaenaRepository faenaRepo;
    private final FaenaRegistroRepository regRepo;
    private final CiudadanoRepository ciudadanoRepo;
    private final FaenaPagoRepository pagoRepo;

    public FaenaService(FaenaRepository faenaRepo, FaenaRegistroRepository regRepo, CiudadanoRepository ciudadanoRepo,
            FaenaPagoRepository pagoRepo) {
        this.faenaRepo = faenaRepo;
        this.regRepo = regRepo;
        this.ciudadanoRepo = ciudadanoRepo;
        this.pagoRepo = pagoRepo;
    }

    @Transactional
    public void asignarATodosLosActivos(Long faenaId) {
        var faena = faenaRepo.findById(faenaId).orElseThrow();
        var activos = ciudadanoRepo.findByActivoTrueOrderByClaveConsecutivaDesc(); // ya lo tienes

        for (var c : activos) {
            regRepo.findByFaenaIdAndCiudadanoId(faenaId, c.getId()).orElseGet(() -> {
                FaenaRegistro r = new FaenaRegistro();
                r.setFaena(faena);
                r.setCiudadano(c);
                r.setEstado(FaenaEstado.PENDIENTE);
                return regRepo.save(r);
            });
        }
    }

    @Transactional
    public void marcarEstado(Long faenaId, Long ciudadanoId, FaenaEstado estado) {
        var reg = regRepo.findByFaenaIdAndCiudadanoId(faenaId, ciudadanoId).orElseThrow();
        reg.setEstado(estado);

        if (estado == FaenaEstado.CUMPLIDA || estado == FaenaEstado.PAGADA || estado == FaenaEstado.REPRESENTANTE) {
            reg.setFechaCumplimiento(LocalDateTime.now());
        } else {
            reg.setFechaCumplimiento(null);
        }

        regRepo.save(reg);
    }

    @Transactional
    public void registrarPago(Long registroId, FaenaPago pago) {

        FaenaRegistro registro = regRepo.findById(registroId)
                .orElseThrow(() -> new IllegalArgumentException("Registro de faena no encontrado: " + registroId));

        pago.setFaenaRegistro(registro);

        if (pago.getFechaPago() == null) {
            pago.setFechaPago(LocalDateTime.now());
        }

        pagoRepo.save(pago);

        BigDecimal totalPagado = pagoRepo.totalPagadoPorRegistro(registroId);
        BigDecimal costo = registro.getFaena().getCosto();

        if (costo != null && totalPagado.compareTo(costo) >= 0) {
            registro.setEstado(FaenaEstado.PAGADA);
            registro.setFechaCumplimiento(LocalDateTime.now());
            regRepo.save(registro);
        }
    }
}