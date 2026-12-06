package sistemamatriculas.excepciones;

public class CupoNoDisponibleException extends RuntimeException {

    public CupoNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}
