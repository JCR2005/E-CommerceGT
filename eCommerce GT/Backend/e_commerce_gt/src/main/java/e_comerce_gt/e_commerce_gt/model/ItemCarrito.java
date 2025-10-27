package e_comerce_gt.e_commerce_gt.model;

public class ItemCarrito {

    private int id;

    private int idArticle;

    private String nombre;

    private double precio;

    private boolean disponible;

    private int cantidad;

    private String imagenB64;

    private int stock;

    public ItemCarrito() {

    }

    public ItemCarrito(int cantidad, boolean disponible, int id, int idArticle, String imagenB64, String nombre, double precio, int stock) {
        this.cantidad = cantidad;
        this.disponible = disponible;
        this.id = id;
        this.idArticle = idArticle;
        this.imagenB64 = imagenB64;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdArticle() {
        return idArticle;
    }

    public void setIdArticle(int idArticle) {
        this.idArticle = idArticle;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getImagenB64() {
        return imagenB64;
    }

    public void setImagenB64(String imagenB64) {
        this.imagenB64 = imagenB64;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

}
