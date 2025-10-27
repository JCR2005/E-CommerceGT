package e_comerce_gt.e_commerce_gt.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "articulo")
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "id_cliente")
    private int idCliente;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "precio")
    private double precio;

    @Column(name = "stock")
    private int stock;

    @Column(name = "url_imagen")
    private String urlImage;

    @Column(name = "condicion")
    private String condicion;

    @Enumerated(EnumType.STRING)
    @Column(name = "estatus")
    private Estatus estatus;

    @Column(name = "fecha")
    private Date fecha;

    public Article() {
    }

    public Article(int idCliente, String nombre, String descripcion, double precio, int stock, String urlImage, String condicion, Estatus estatus, Date fecha) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.urlImage = urlImage;
        this.condicion = condicion;
        this.estatus = estatus;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public String getUrlImage() {
        return urlImage;
    }

    public String getCondicion() {
        return condicion;
    }

    public Estatus getEstatus() {
        return estatus;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setUrlImage(String urlImage) {
        this.urlImage = urlImage;
    }

    public void setCondicion(String condicion) {
        this.condicion = condicion;
    }

    public void setEstatus(Estatus estatus) {
        this.estatus = estatus;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

}
