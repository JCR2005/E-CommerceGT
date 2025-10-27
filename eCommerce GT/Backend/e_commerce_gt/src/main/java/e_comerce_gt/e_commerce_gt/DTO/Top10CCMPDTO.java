package e_comerce_gt.e_commerce_gt.DTO;

public class Top10CCMPDTO {

    private final int idUsuario;
    private final String nombreUsuario;
    private final int cantidadCompras;

    public Top10CCMPDTO(int idUsuario, String nombreUsuario, int cantidadCompras) {
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.cantidadCompras = cantidadCompras;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public int getCantidadCompras() {
        return cantidadCompras;
    }
}
