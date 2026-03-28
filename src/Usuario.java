public class Usuario {
    private String Usuario;
    private String contrasenia;

    public Usuario() {
    }

    public Usuario(String usuario, String contrasenia) {
        Usuario = usuario;
        this.contrasenia = contrasenia;
    }

    public String getUsuario() {
        return Usuario;
    }

    public void setUsuario(String usuario) {
        Usuario = usuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }
}
