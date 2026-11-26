
package mx.com.alfirkti.sigcilat.faena;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import mx.com.alfirkti.sigcilat.Ciudadano.Ciudadano;

@Entity
@Table(name = "faena_registro",
       uniqueConstraints = @UniqueConstraint(columnNames = {"faena_id","ciudadano_id"}))
public class FaenaRegistro {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "faena_id")
    private Faena faena;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "ciudadano_id")
    private Ciudadano ciudadano;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private FaenaEstado estado = FaenaEstado.PENDIENTE;

    private LocalDateTime fechaCumplimiento;

    private BigDecimal montoPagado;

    @Column(length = 50)
    private String folioRecibo;

    @Column(columnDefinition = "text")
    private String observaciones;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Faena getFaena() {
        return faena;
    }

    public void setFaena(Faena faena) {
        this.faena = faena;
    }

    public Ciudadano getCiudadano() {
        return ciudadano;
    }

    public void setCiudadano(Ciudadano ciudadano) {
        this.ciudadano = ciudadano;
    }

    public FaenaEstado getEstado() {
        return estado;
    }

    public void setEstado(FaenaEstado estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaCumplimiento() {
        return fechaCumplimiento;
    }

    public void setFechaCumplimiento(LocalDateTime fechaCumplimiento) {
        this.fechaCumplimiento = fechaCumplimiento;
    }

    public BigDecimal getMontoPagado() {
        return montoPagado;
    }

    public void setMontoPagado(BigDecimal montoPagado) {
        this.montoPagado = montoPagado;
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

    // getters/setters

    
}