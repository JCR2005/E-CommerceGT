package e_comerce_gt.e_commerce_gt.DTO;

public class Top10CCMAEVDTO {

    private final int idUsuario;
    private final String nombreUsuario;
    private final int cantidadArticulosEnVenta;

    public Top10CCMAEVDTO(int idUsuario, String nombreUsuario, int cantidadArticulosEnVenta) {
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.cantidadArticulosEnVenta = cantidadArticulosEnVenta;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public int getCantidadArticulosEnVenta() {
        return cantidadArticulosEnVenta;
    }

}
