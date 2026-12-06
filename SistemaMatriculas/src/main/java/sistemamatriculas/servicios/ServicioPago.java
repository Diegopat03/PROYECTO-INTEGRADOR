package sistemamatriculas.servicios;

import sistemamatriculas.dominio.Pago;
import sistemamatriculas.interfaces.ProcesadorPago;

public class ServicioPago {

    private ProcesadorPago procesador;

    public ServicioPago(ProcesadorPago procesador) {
        if (procesador == null) {
            throw new IllegalArgumentException("El procesador es obligatorio");
        }

        this.procesador = procesador;
    }

    public boolean realizarPago(Pago pago) {
        if (pago == null) {
            throw new IllegalArgumentException("El pago es obligatorio");
        }

        boolean resultado = procesador.procesarPago(pago);

        if (resultado) {
            pago.getMatricula().asociarPago(pago);
        }

        return resultado;
    }

    
}
