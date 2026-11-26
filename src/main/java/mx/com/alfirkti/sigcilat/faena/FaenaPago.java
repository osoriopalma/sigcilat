package mx.com.alfirkti.sigcilat.faena;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "faena_pago")
public class FaenaPago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "faena_registro_id")
    private FaenaRegistro faenaRegistro;

    @Column(nullable = false)
    private BigDecimal monto;

    @Column(name = "fecha_pago", nullable = false)
    private LocalDateTime fechaPago = LocalDateTime.now();

    @Column(name = "folio_recibo", length = 50)
    private String folioRecibo;

    @Column(columnDefinition = "text")
    private String observaciones;

    public FaenaPago() {
    }

    public Long getId() {
        return id;
    }

    public FaenaRegistro getFaenaRegistro() {
        return faenaRegistro;
    }

    public void setFaenaRegistro(FaenaRegistro faenaRegistro) {
        this.faenaRegistro = faenaRegistro;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public LocalDateTime getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(LocalDateTime fechaPago) {
        this.fechaPago = fechaPago;
    }

    public String getFolioRecibo() {
        return folioRecibo;
    }

    public void setFolioRecibo(String folioRecibo) {
        this.folioRecibo = folioRecibo;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}