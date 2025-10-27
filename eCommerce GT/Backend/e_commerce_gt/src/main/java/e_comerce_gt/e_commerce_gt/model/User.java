package e_comerce_gt.e_commerce_gt.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad JPA que representa a un usuario del sistema.
 * <p>
 * Esta clase mapea la tabla {@code usuario} en la base de datos y contiene
 * los datos mínimos necesarios para identificación y autorización dentro de la
 * aplicación: identificador, datos personales, credenciales (almacenadas
 * como hash), rol y metadatos como fecha de registro y edad.
 *
 * Notas de diseño:
 * <ul>
 *   <li>Los campos que contienen información sensible (por ejemplo
 *       {@code password}) deben almacenarse en la base de datos como hashes</li>
 *   <li>Al serializar la entidad para respuestas públicas evite incluir
 *       {@code password} u otros datos sensibles</li>
 * </ul>
 *
 * Uso típico:
 * <pre>
 *   User u = new User();
 *   u.setCorreo("usuario@example.com");
 *   u.setPassword(hashedPassword);
 * </pre>
 *
 * @author Carlos Rodriguez
 */
@Entity
@Table(name = "usuario")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    /** Identificador numérico (clave primaria, autogenerada). */
    private int id;

    @Column(name = "nombre")
    /** Nombre completo del usuario. */
    private String nombre;

    @Column(name = "correo")
    /** Correo electrónico único del usuario usado como login. */
    private String correo;

    @Column(name = "password")
    /** Contraseña hasheada del usuario. Nunca almacenar la contraseña en claro. */
    private String password;

    @Column(name = "rol")
    /** Rol o autoridad del usuario (ej. administrador, cliente). */
    private String rol;

    @Column(name = "idGoogle")
    /** Identificador externo vinculado (por ejemplo, id de Google OAuth). */
    private String idGoogle;

    @Column(name = "fecharegistro")
    /** Fecha en la que el usuario se registró en el sistema. */
    private Date fechaRegistro;

    @Column(name = "edad")
    /** Edad del usuario (valor entero). */
    private int edad;

    /**
     * Constructor por defecto requerido por JPA.
     */
    public User() {
    }

    /**
     * Constructor completo de conveniencia.
     *
     * @param id           identificador del usuario
     * @param nombre       nombre completo
     * @param correo       correo electrónico (login)
     * @param password     contraseña hasheada
     * @param rol          rol o perfil del usuario
     * @param idGoogle     id externo (Google u otro proveedor)
     * @param fechaRegistro fecha de registro
     * @param edad         edad del usuario
     */
    public User(int id, String nombre, String correo, String password, String rol, String idGoogle, Date fechaRegistro, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.password = password;
        this.rol = rol;
        this.idGoogle = idGoogle;
        this.fechaRegistro = fechaRegistro;
        this.edad = edad;
    }

    /**
     * Obtiene el identificador del usuario.
     *
     * @return id primario del usuario
     */
    public int getId() {
        return id;
    }

    /**
     * Establece el identificador del usuario.
     *
     * @param id id a asignar
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre completo del usuario.
     *
     * @return nombre completo
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre completo del usuario.
     *
     * @param nombre nombre a asignar
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el correo electrónico del usuario.
     *
     * @return correo electrónico
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Establece el correo electrónico del usuario.
     *
     * @param correo correo a asignar
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Obtiene la contraseña hasheada del usuario.
     *
     * @return contraseña hasheada
     */
    public String getPassword() {
        return password;
    }

    /**
     * Establece la contraseña (se espera que sea un hash).
     *
     * @param password contraseña hasheada a asignar
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Obtiene el rol del usuario.
     *
     * @return rol como cadena
     */
    public String getRol() {
        return rol;
    }

    /**
     * Establece el rol del usuario.
     *
     * @param rol rol a asignar
     */
    public void setRol(String rol) {
        this.rol = rol;
    }

    /**
     * Obtiene el identificador externo (p. ej. Google) si existe.
     *
     * @return id externo o {@code null}
     */
    public String getIdGoogle() {
        return idGoogle;
    }

    /**
     * Establece el identificador externo del usuario.
     *
     * @param idGoogle identificador externo
     */
    public void setIdGoogle(String idGoogle) {
        this.idGoogle = idGoogle;
    }

    /**
     * Obtiene la fecha de registro del usuario en el sistema.
     *
     * @return fecha de registro
     */
    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    /**
     * Establece la fecha de registro del usuario.
     *
     * @param fechaRegistro fecha a asignar
     */
    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    /**
     * Obtiene la edad del usuario.
     *
     * @return edad como entero
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Establece la edad del usuario.
     *
     * @param edad edad a asignar
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     * Devuelve una representación en cadena del objeto User con los campos más
     * relevantes.
     * <p>
     * Atención: este método incluye campos sensibles como {@code password}. No
     * utilice la salida de {@code toString()} en logs públicos ni en lugares
     * donde puedan exponerse datos de usuarios en texto claro.
     *
     * @return representación en texto del usuario
     */
    @Override
    public String toString() {
        return "User [id=" + id + ", nombre=" + nombre + ", correo=" + correo + ", password=" + password + ", rol=" + rol
                + ", idGoogle=" + idGoogle + ", fechaRegistro=" + fechaRegistro + "]";
    }
}
