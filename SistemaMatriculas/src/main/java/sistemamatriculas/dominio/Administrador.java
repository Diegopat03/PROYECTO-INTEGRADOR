package sistemamatriculas.dominio;

public class Administrador extends Persona {

    private String usuario;

    public Administrador(String identificacion, String nombre, String usuario) {
        super(identificacion, nombre);

        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("El usuario es obligatorio");
        }

        this.usuario = usuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void gestionarCursos() {
        System.out.println("Gestionando cursos");
    }

    public void consultarMatriculas() {
        System.out.println("Consultando matrículas");
    }
}
