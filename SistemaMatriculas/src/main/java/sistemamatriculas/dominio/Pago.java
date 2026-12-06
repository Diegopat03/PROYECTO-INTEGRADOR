package sistemamatriculas.dominio;

import sistemamatriculas.excepciones.PagoInvalidoException;


public class Pago {

    private String codigo;
    private double valor;
    private String estado;
    private Matricula matricula;

    public Pago(String codigo, double valor, Matricula matricula) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio");
        }

        if (valor <= 0) {
        throw new PagoInvalidoException(
            "El valor del pago debe ser mayor que cero"
            );
        }

        if (matricula == null) {
            throw new IllegalArgumentException("La matrícula es obligatoria");
        }

        this.codigo = codigo;
        this.valor = valor;
        this.matricula = matricula;
        this.estado = "Pendiente";
    }

    public String getCodigo() {
        return codigo;
    }

    public double getValor() {
        return valor;
    }

    public String getEstado() {
        return estado;
    }

    public Matricula getMatricula() {
        return matricula;
    }

    public void registrarPago() {
        estado = "Pagado";
    }
}
