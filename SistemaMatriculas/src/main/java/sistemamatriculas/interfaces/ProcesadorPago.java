package sistemamatriculas.interfaces;

import sistemamatriculas.dominio.Pago;

public interface ProcesadorPago {

    boolean procesarPago(Pago pago);
}
