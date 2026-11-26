package mx.com.alfirkti.sigcilat.faena;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface FaenaPagoRepository extends JpaRepository<FaenaPago, Long> {

    List<FaenaPago> findByFaenaRegistroIdOrderByFechaPagoDesc(Long faenaRegistroId);

    @Query("""
                select coalesce(sum(p.monto), 0)
                from FaenaPago p
                where p.faenaRegistro.id = :faenaRegistroId
            """)
    BigDecimal totalPagadoPorRegistro(Long faenaRegistroId);
}