package sistemamatriculas.infraestructura;

import sistemamatriculas.dominio.Pago;
import sistemamatriculas.interfaces.ProcesadorPago;

public class ProcesadorPagoSimulado implements ProcesadorPago {

    @Override
    public boolean procesarPago(Pago pago) {

        if (pago == null) {
            throw new IllegalArgumentException("El pago no puede ser nulo");
        }

        pago.registrarPago();

        System.out.println("Pago procesado correctamente");

        return true;
    }
}
