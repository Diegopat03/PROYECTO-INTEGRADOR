package sistemamatriculas.dominio;

public class Notificacion {

    private String mensaje;
    private String fecha;
    private Estudiante estudiante;

    public Notificacion(String mensaje, String fecha, Estudiante estudiante) {
        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("El mensaje es obligatorio");
        }

        if (fecha == null || fecha.isBlank()) {
            throw new IllegalArgumentException("La fecha es obligatoria");
        }

        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante es obligatorio");
        }

        this.mensaje = mensaje;
        this.fecha = fecha;
        this.estudiante = estudiante;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getFecha() {
        return fecha;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void crearNotificacion() {
        System.out.println("Notificación: " + mensaje);
    }
}
