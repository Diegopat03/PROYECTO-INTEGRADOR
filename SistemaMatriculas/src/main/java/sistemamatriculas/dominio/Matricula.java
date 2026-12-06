package sistemamatriculas.dominio;

public class Matricula {

    private String codigo;
    private String estado;
    private Estudiante estudiante;
    private Curso curso;
    private PeriodoAcademico periodo;
    private Pago pago;
    private boolean registrada = false;

    public Matricula(String codigo, Estudiante estudiante,
                    Curso curso, PeriodoAcademico periodo) {

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio");
        }

        if (estudiante == null || curso == null || periodo == null) {
            throw new IllegalArgumentException("Los datos de matrícula son obligatorios");
        }

        this.codigo = codigo;
        this.estudiante = estudiante;
        this.curso = curso;
        this.periodo = periodo;
        this.estado = "Pendiente";
    }

    public String getCodigo() {
        return codigo;
    }

    public String getEstado() {
        return estado;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Curso getCurso() {
        return curso;
    }

    public PeriodoAcademico getPeriodo() {
        return periodo;
    }

    public void registrar() {
        if (registrada) {
            throw new IllegalStateException("La matrícula ya fue registrada");
        }

        curso.ocuparCupo();
        registrada = true;
    }

    public void confirmar() {
        if (!registrada) {
            throw new IllegalStateException("La matrícula no ha sido registrada");
        }

        if (pago == null || !pago.getEstado().equals("Pagado")) {
            throw new IllegalStateException(
                "No se puede confirmar la matrícula sin realizar el pago"
            );
        }

        estado = "Confirmada";
    }

    public void asociarPago(Pago pago) {
        if (pago == null) {
            throw new IllegalArgumentException("El pago es obligatorio");
        }

        this.pago = pago;
    }
}
