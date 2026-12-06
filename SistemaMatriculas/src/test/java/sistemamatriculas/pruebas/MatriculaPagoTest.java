package sistemamatriculas.pruebas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import sistemamatriculas.dominio.*;
import sistemamatriculas.infraestructura.ProcesadorPagoSimulado;
import sistemamatriculas.servicios.ServicioPago;

public class MatriculaPagoTest {

    @Test
    void noConfirmarMatriculaSinPagoRealizado() {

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

        Pago pago = new Pago("PAG01", 150000, matricula);

        matricula.asociarPago(pago);

        assertThrows(IllegalStateException.class, () -> {
            matricula.confirmar();
        });
    }

    @Test
    void confirmarMatriculaDespuesDeRealizarPago() {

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

        Pago pago = new Pago("PAG01", 150000, matricula);

        ServicioPago servicioPago = new ServicioPago(
            new ProcesadorPagoSimulado()
        );

        servicioPago.realizarPago(pago);
        matricula.confirmar();

        assertEquals("Pagado", pago.getEstado());
        assertEquals("Confirmada", matricula.getEstado());
    }
}
