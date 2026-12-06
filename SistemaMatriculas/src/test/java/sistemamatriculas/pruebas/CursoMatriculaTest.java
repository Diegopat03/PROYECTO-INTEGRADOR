package sistemamatriculas.pruebas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import sistemamatriculas.servicios.ServicioMatricula;
import sistemamatriculas.excepciones.MatriculaDuplicadaException;
import sistemamatriculas.dominio.Curso;
import sistemamatriculas.dominio.Estudiante;
import sistemamatriculas.dominio.Matricula;
import sistemamatriculas.dominio.PeriodoAcademico;
import sistemamatriculas.excepciones.CupoNoDisponibleException;

public class CursoMatriculaTest {

    @Test
    void crearCursoCorrectamente() {
        Curso curso = new Curso("C01", "Programacion", 20);

        assertEquals("C01", curso.getCodigo());
        assertEquals("Programacion", curso.getNombre());
        assertEquals(20, curso.getCuposDisponibles());
    }

    @Test
    void ocuparCupoDisminuyeDisponibilidad() {
        Curso curso = new Curso("C01", "Programacion", 5);

        curso.ocuparCupo();

        assertEquals(4, curso.getCuposDisponibles());
    }

    @Test
    void noPermitirCuposNegativos() {
        Curso curso = new Curso("C01", "Programacion", 1);

        curso.ocuparCupo();

        assertThrows(CupoNoDisponibleException.class, () -> {
            curso.ocuparCupo();
        });
    }

    @Test
    void registrarMatriculaOcupaUnCupo() {
        Estudiante estudiante = new Estudiante(
            "EST01", "Carlos Perez", "carlos@gmail.com"
        );

        Curso curso = new Curso("C01", "Programacion", 10);

        PeriodoAcademico periodo = new PeriodoAcademico(
            "P01", "2026-2"
        );

        Matricula matricula = new Matricula(
            "M01", estudiante, curso, periodo
        );

        matricula.registrar();

        assertEquals(9, curso.getCuposDisponibles());
        assertEquals("Pendiente", matricula.getEstado());
    }


    @Test
    void noPermitirMatriculasDuplicadas() {

        Estudiante estudiante = new Estudiante(
            "EST01", "Carlos Perez", "carlos@gmail.com"
        );

        Curso curso = new Curso("C01", "Programacion", 10);

        PeriodoAcademico periodo = new PeriodoAcademico(
            "P01", "2026-2"
        );

        Matricula primera = new Matricula(
            "M01", estudiante, curso, periodo
        );

        Matricula segunda = new Matricula(
            "M02", estudiante, curso, periodo
        );

        ServicioMatricula servicio = new ServicioMatricula();

        servicio.registrarMatricula(primera);

        assertThrows(MatriculaDuplicadaException.class, () -> {
            servicio.registrarMatricula(segunda);
        });
    }

}
