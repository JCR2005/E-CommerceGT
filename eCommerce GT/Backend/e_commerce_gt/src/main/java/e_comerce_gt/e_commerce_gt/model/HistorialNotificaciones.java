package e_comerce_gt.e_commerce_gt.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "historial_notificaciones")
public class HistorialNotificaciones {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    /**
     * Identificador numérico (clave primaria, autogenerada).
     */
    private int id;

    @Column(name = "id_usuario")
    /**
     * Identificador del usuario asociado a la notificación.
     */
    private int idUsuario;

    @Column(name = "tipo_notificacion")
    /**
     * Tipo de notificación (ej. 'aprobación', 'rechazo').
     */
    private String tipoNotificacion;

    @Column(name = "mensaje", columnDefinition = "TEXT", nullable = false)
    /**
     * Mensaje o contenido de la notificación enviada.
     */
    private String mensaje;

    @Column(name = "fecha")
    /**
     * Fecha y hora en que se envió la notificación.
     */
    private Date fecha;

    public HistorialNotificaciones() {
    }

    public HistorialNotificaciones(int idUsuario, String tipoNotificacion, String mensaje, Date fecha) {
        this.idUsuario = idUsuario;
        this.tipoNotificacion = tipoNotificacion;
        this.mensaje = mensaje;
        System.out.println("DEBUG HistorialNotificaciones -> mensaje length=" + (mensaje == null ? 0 : mensaje.length()));
        System.out.println("DEBUG HistorialNotificaciones -> mensaje preview=" + mensaje);
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getTipoNotificacion() {
        return tipoNotificacion;
    }

    public void setTipoNotificacion(String tipoNotificacion) {
        this.tipoNotificacion = tipoNotificacion;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

}
