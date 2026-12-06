package sistemamatriculas.dominio;

import sistemamatriculas.excepciones.CupoNoDisponibleException;
import sistemamatriculas.excepciones.CupoNoDisponibleException;

public class Curso {

    private String codigo;
    private String nombre;
    private int cupoMaximo;
    private int cuposDisponibles;

    public Curso(String codigo, String nombre, int cupoMaximo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio");
        }

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (cupoMaximo <= 0) {
            throw new IllegalArgumentException("El cupo debe ser mayor que cero");
        }

        this.codigo = codigo;
        this.nombre = nombre;
        this.cupoMaximo = cupoMaximo;
        this.cuposDisponibles = cupoMaximo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCupoMaximo() {
        return cupoMaximo;
    }

    public int getCuposDisponibles() {
        return cuposDisponibles;
    }

    public void consultarCupos() {
        System.out.println("Cupos disponibles: " + cuposDisponibles);
    }

    public void ocuparCupo() {
    if (cuposDisponibles <= 0) {
        throw new CupoNoDisponibleException(
            "No hay cupos disponibles en este curso"
        );
    }

    cuposDisponibles--;
    }

}
