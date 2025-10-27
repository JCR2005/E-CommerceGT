package e_comerce_gt.e_commerce_gt.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pago")
public class pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne
    @JoinColumn(name = "id_venta", nullable = false)
    private venta venta;

    @Column(name = "monto")
    private double monto;

    @Column(name = "fecha")
    private Date fecha;

    @Column(name = "tarjeta_asociada")
    private String tarjetaAsociada;

    public pago() {
    }

    public pago(int id, venta venta, double monto, Date fecha, String tarjetaAsociada) {
        this.id = id;
        this.venta = venta;
        this.monto = monto;
        this.fecha = fecha;
        this.tarjetaAsociada = tarjetaAsociada;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public venta getVenta() {
        return venta;
    }

    public void setVenta(venta venta) {
        this.venta = venta;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getTarjetaAsociada() {
        return tarjetaAsociada;
    }

    public void setTarjetaAsociada(String tarjetaAsociada) {
        this.tarjetaAsociada = tarjetaAsociada;
    }

}
