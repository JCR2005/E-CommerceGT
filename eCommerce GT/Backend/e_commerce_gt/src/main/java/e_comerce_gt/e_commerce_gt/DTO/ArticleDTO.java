package e_comerce_gt.e_commerce_gt.DTO;

import java.time.LocalDate;
import java.util.List;

import e_comerce_gt.e_commerce_gt.model.Estatus;

public class ArticleDTO {

    private int idArticulo;
    private String nombre;
    private String nombreCliente;
    private String descripcion;
    private double precio;
    private int stock;
    private String imagenB64;
    private List<Integer> categorias;
    private List<String> nombresCategorias;
    private String estado;
    private LocalDate fecha;
    private Estatus estatus;

    public ArticleDTO() {
    }

    public int getIdArticulo() {
        return idArticulo;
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

    public String getImagenB64() {
        return imagenB64;
    }

    public List<Integer> getCategorias() {
        return categorias;
    }

    public String getEstado() {
        return estado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public void setIdArticulo(int idArticulo) {
        this.idArticulo = idArticulo;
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

    public void setImagenB64(String imagenB64) {
        this.imagenB64 = imagenB64;
    }

    public void setCategorias(List<Integer> categorias) {
        this.categorias = categorias;
    }

    public List<String> getNombresCategorias() {
        return nombresCategorias;
    }

    public void setNombresCategorias(List<String> nombresCategorias) {
        this.nombresCategorias = nombresCategorias;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Estatus getEstatus() {
        return estatus;
    }

    public void setEstatus(Estatus estatus) {
        this.estatus = estatus;
    }

}
