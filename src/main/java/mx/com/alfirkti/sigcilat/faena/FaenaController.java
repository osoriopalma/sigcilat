package mx.com.alfirkti.sigcilat.faena;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/faenas")
public class FaenaController {

    private final FaenaRepository faenaRepo;
    private final FaenaRegistroRepository regRepo;
    private final FaenaService faenaService;
    private final FaenaPagoRepository pagoRepo;

    public FaenaController(FaenaRepository faenaRepo, FaenaRegistroRepository regRepo, FaenaService faenaService,
            FaenaPagoRepository pagoRepo) {
        this.faenaRepo = faenaRepo;
        this.regRepo = regRepo;
        this.faenaService = faenaService;
        this.pagoRepo = pagoRepo;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("faenas", faenaRepo.findAllByOrderByFechaDesc());
        return "faenas/lista";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("faena", new Faena());
        return "faenas/nueva";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Faena faena) {
        faenaRepo.save(faena);
        return "redirect:/faenas";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        var faena = faenaRepo.findById(id).orElseThrow();
        var registros = regRepo
                .findByFaenaIdOrderByCiudadanoApellidoPaternoAscCiudadanoApellidoMaternoAscCiudadanoNombreAsc(id);

        model.addAttribute("faena", faena);
        model.addAttribute("registros", registros);

        model.addAttribute("pendientes", regRepo.countByFaenaIdAndEstado(id, FaenaEstado.PENDIENTE));
        model.addAttribute("cumplidas", regRepo.countByFaenaIdAndEstado(id, FaenaEstado.CUMPLIDA));
        model.addAttribute("pagadas", regRepo.countByFaenaIdAndEstado(id, FaenaEstado.PAGADA));
        model.addAttribute("representante", regRepo.countByFaenaIdAndEstado(id, FaenaEstado.REPRESENTANTE));

        return "faenas/detalle";
    }

    @PostMapping("/{id}/asignar-todos")
    public String asignarTodos(@PathVariable Long id) {
        faenaService.asignarATodosLosActivos(id);
        return "redirect:/faenas/" + id;
    }

    @PostMapping("/{id}/ciudadano/{cid}/estado")
    public String cambiarEstado(@PathVariable Long id, @PathVariable Long cid, @RequestParam FaenaEstado estado) {
        faenaService.marcarEstado(id, cid, estado);
        return "redirect:/faenas/" + id;
    }

    @PostMapping("/{id}/registro/{registroId}/pago")
    public String registrarPago(
            @PathVariable Long id,
            @PathVariable Long registroId,
            @ModelAttribute FaenaPago pago) {

        faenaService.registrarPago(registroId, pago);

        return "redirect:/faenas/" + id;
    }
}