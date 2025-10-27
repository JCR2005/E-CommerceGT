package e_comerce_gt.e_commerce_gt.model;

import e_comerce_gt.e_commerce_gt.utilis.TipoDestinatario;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "detalle_pago")
public class detallePago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne
    @JoinColumn(name = "id_pago", nullable = false)
    private pago pago;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_destinatario")
    private TipoDestinatario tipoDestinatario;

    @Column(name = "monto")
    private double monto;

    public detallePago() {
    }

    public detallePago(int id, pago pago, TipoDestinatario tipoDestinatario, double monto) {
        this.id = id;
        this.pago = pago;
        this.tipoDestinatario = tipoDestinatario;
        this.monto = monto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public pago getPago() {
        return pago;
    }

    public void setPago(pago pago) {
        this.pago = pago;
    }

    public TipoDestinatario getTipoDestinatario() {
        return tipoDestinatario;
    }

    public void setTipoDestinatario(TipoDestinatario tipoDestinatario) {
        this.tipoDestinatario = tipoDestinatario;
    }

    public double getMonto() {
        return monto;

    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

}
