package e_comerce_gt.e_commerce_gt.model;

import java.sql.Date;

import e_comerce_gt.e_commerce_gt.utilis.estadoVenta;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "venta")
public class venta {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "id_articulo")
    private int idArticulo;

    @Column(name = "id_usuario")
    private int idUsuario;

    @Column(name = "cantidad")
    private int cantidad;

    @Column(name = "fecha_venta")
    private Date fechaVenta;

    @Column(name = "estado")
    @Enumerated(EnumType.STRING)
    private estadoVenta estado;

    public venta() {
    }

    public venta(int id, int idArticulo, int idUsuario, int cantidad, Date fechaVenta, estadoVenta estado) {
        this.id = id;
        this.idArticulo = idArticulo;
        this.idUsuario = idUsuario;
        this.cantidad = cantidad;
        this.fechaVenta = fechaVenta;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdArticulo() {
        return idArticulo;
    }

    public void setIdArticulo(int idArticulo) {
        this.idArticulo = idArticulo;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Date getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(Date fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public estadoVenta getEstado() {
        return estado;
    }

    public void setEstado(estadoVenta estado) {
        this.estado = estado;
    }

}
