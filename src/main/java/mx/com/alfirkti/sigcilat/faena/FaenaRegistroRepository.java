package mx.com.alfirkti.sigcilat.faena;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FaenaRegistroRepository extends JpaRepository<FaenaRegistro, Long> {

    List<FaenaRegistro> findByFaenaIdOrderByCiudadanoApellidoPaternoAscCiudadanoApellidoMaternoAscCiudadanoNombreAsc(
            Long faenaId);

    Optional<FaenaRegistro> findByFaenaIdAndCiudadanoId(Long faenaId, Long ciudadanoId);

    long countByFaenaIdAndEstado(Long faenaId, FaenaEstado estado);

    List<FaenaRegistro> findByCiudadanoIdOrderByFaenaFechaDesc(Long ciudadanoId);

    long countByCiudadanoIdAndEstado(Long ciudadanoId, FaenaEstado estado);
}