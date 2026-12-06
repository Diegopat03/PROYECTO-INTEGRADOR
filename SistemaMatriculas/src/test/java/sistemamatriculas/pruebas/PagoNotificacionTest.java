package sistemamatriculas.pruebas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import sistemamatriculas.dominio.*;
import sistemamatriculas.infraestructura.*;
import sistemamatriculas.servicios.*;
import sistemamatriculas.excepciones.PagoInvalidoException;

public class PagoNotificacionTest {

    @Test
    void crearPagoCorrectamente() {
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

        assertEquals(150000, pago.getValor());
        assertEquals("Pendiente", pago.getEstado());
    }

    @Test
    void noPermitirPagoConValorInvalido() {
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

        assertThrows(PagoInvalidoException.class, () -> {
            new Pago("PAG01", 0, matricula);
        });
    }

    @Test
    void procesarPagoCambiaEstado() {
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

        ProcesadorPagoSimulado procesador = new ProcesadorPagoSimulado();

        boolean resultado = procesador.procesarPago(pago);

        assertTrue(resultado);
        assertEquals("Pagado", pago.getEstado());
    }

    @Test
    void enviarNotificacionCorrectamente() {
        Estudiante estudiante = new Estudiante(
            "EST01", "Carlos Perez", "carlos@gmail.com"
        );

        Notificacion notificacion = new Notificacion(
            "Matricula registrada", "06/12/2026", estudiante
        );

        NotificacionInterna canal = new NotificacionInterna();

        assertDoesNotThrow(() -> canal.enviarNotificacion(notificacion));
    }
}
