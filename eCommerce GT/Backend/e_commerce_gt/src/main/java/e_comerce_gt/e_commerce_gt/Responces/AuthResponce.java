package e_comerce_gt.e_commerce_gt.Responces;

public final class AuthResponce {

    private String token;

    private String ruta;

    private String mensaje;

    public AuthResponce(String token, String rol, String mensaje) {
        this.token = token;
        this.ruta = this.asignarRuta(rol);
        this.mensaje = mensaje;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String asignarRuta(String rol) {
        return switch (rol) {
            case "administrador" ->
                "/paginaPrincipalAdministrador";
            case "logistica" ->
                "/user/home";
            case "cliente" ->
                "/cliente/home";
            case "moderador" ->
                "/moderador/paginaPrincipalModerador";
            default ->
                "/login";
        };
    }

}
