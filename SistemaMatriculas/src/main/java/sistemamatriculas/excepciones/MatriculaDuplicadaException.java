package sistemamatriculas.excepciones;

public class MatriculaDuplicadaException extends RuntimeException {

    public MatriculaDuplicadaException(String mensaje) {
        super(mensaje);
    }
}
