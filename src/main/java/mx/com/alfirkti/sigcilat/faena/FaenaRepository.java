package mx.com.alfirkti.sigcilat.faena;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FaenaRepository extends JpaRepository<Faena, Long> {
    List<Faena> findAllByOrderByFechaDesc();
}