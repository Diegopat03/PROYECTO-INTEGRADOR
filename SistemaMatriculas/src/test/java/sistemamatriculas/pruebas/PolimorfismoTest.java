package sistemamatriculas.pruebas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import sistemamatriculas.dominio.*;
import sistemamatriculas.interfaces.*;
import sistemamatriculas.infraestructura.*;
import sistemamatriculas.servicios.*;

public class PolimorfismoTest {

    @Test
    void procesarPagoMedianteInterfaz() {

        Estudiante estudiante = new Estudiante(
            "01", "Carlos Perez", "carlos@gmail.com"
        );

        Curso curso = new Curso("C01", "Programacion", 10);
        PeriodoAcademico periodo = new PeriodoAcademico("P01", "2026-2");

        Matricula matricula = new Matricula(
            "M01", estudiante, curso, periodo
        );

        Pago pago = new Pago("PAG01", 150000, matricula);

        ProcesadorPago procesador = new ProcesadorPagoSimulado();
        ServicioPago servicio = new ServicioPago(procesador);

        boolean resultado = servicio.realizarPago(pago);

        assertTrue(resultado);
        assertEquals("Pagado", pago.getEstado());
    }

    @Test
    void enviarNotificacionMedianteInterfaz() {

        Estudiante estudiante = new Estudiante(
            "01", "Carlos Perez", "carlos@gmail.com"
        );

        Notificacion notificacion = new Notificacion(
            "Matricula confirmada",
            "05/12/2026",
            estudiante
        );

        CanalNotificacion canal = new NotificacionInterna();
        ServicioNotificacion servicio = new ServicioNotificacion(canal);

        assertDoesNotThrow(() -> servicio.enviar(notificacion));
    }
}
