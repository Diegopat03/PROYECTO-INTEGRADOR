package sistemamatriculas.aplicacion;

import sistemamatriculas.dominio.*;
import sistemamatriculas.infraestructura.*;
import sistemamatriculas.servicios.*;

public class Main {

    public static void main(String[] args) {

        // Crear estudiante
        Estudiante estudiante = new Estudiante(
            "EST01", "Juan Rodriguez", "Juanr@gmail.com"
        );

        // Crear curso y periodo
        Curso curso = new Curso(
            "C01", "Programacion", 10
        );

        PeriodoAcademico periodo = new PeriodoAcademico(
            "P01", "2026-2"
        );

        // Crear matrícula
        Matricula matricula = new Matricula(
            "M01", estudiante, curso, periodo
        );

        // Registrar matrícula
        ServicioMatricula servicioMatricula = new ServicioMatricula();
        servicioMatricula.registrarMatricula(matricula);

        // Crear y procesar pago
        Pago pago = new Pago("PAG01", 150000, matricula);

        ServicioPago servicioPago = new ServicioPago(
            new ProcesadorPagoSimulado()
        );

        servicioPago.realizarPago(pago);

        // Confirmar matrícula
        servicioMatricula.confirmarMatricula(matricula);

        // Crear y enviar notificación
        Notificacion notificacion = new Notificacion(
            "Su matrícula fue confirmada",
            "04/12/2026",
            estudiante
        );

        ServicioNotificacion servicioNotificacion =
            new ServicioNotificacion(new NotificacionInterna());

        servicioNotificacion.enviar(notificacion);

        // Mostrar resultados
        System.out.println("\n--- RESUMEN ---");
        System.out.println("Estudiante: " + estudiante.getNombre());
        System.out.println("Curso: " + curso.getNombre());
        System.out.println("Estado de matrícula: " + matricula.getEstado());
        System.out.println("Estado del pago: " + pago.getEstado());

        curso.consultarCupos();
    }
}
