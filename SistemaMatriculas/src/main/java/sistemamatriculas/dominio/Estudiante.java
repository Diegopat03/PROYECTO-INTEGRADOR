package sistemamatriculas.dominio;

public class Estudiante extends Persona {

    private String correo;

    public Estudiante(String identificacion, String nombre, String correo) {
        super(identificacion, nombre);

        if (correo == null || correo.isBlank()) {
            throw new IllegalArgumentException("El correo es obligatorio");
        }

        this.correo = correo;
    }

    public String getCorreo() {
        return correo;
    }

    public void solicitarMatricula() {
        System.out.println("Solicitud de matrícula realizada");
    }

    public void consultarEstado() {
        System.out.println("Consultando estado de matrícula");
    }
}
