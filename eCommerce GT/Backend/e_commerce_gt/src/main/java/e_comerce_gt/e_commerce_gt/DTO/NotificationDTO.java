package e_comerce_gt.e_commerce_gt.DTO;

public class NotificationDTO {

    private final int id;
    private final String nombreCliente;
    private final String tipoNotificacion;
    private final String mensaje;
    private final String fecha;
    private boolean expandido;

    public NotificationDTO(int id, String nombreCliente, String tipoNotificacion, String mensaje, String fecha, boolean expandido) {
        this.id = id;
        this.nombreCliente = nombreCliente;
        this.tipoNotificacion = tipoNotificacion;
        this.mensaje = mensaje;
        this.fecha = fecha;
        this.expandido = expandido;
    }

    public int getId() {
        return id;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getTipoNotificacion() {
        return tipoNotificacion;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getFecha() {
        return fecha;
    }

    public boolean isExpandido() {
        return expandido;
    }

    public void setExpandido(boolean expandido) {
        this.expandido = expandido;
    }
}
