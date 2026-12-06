package sistemamatriculas.servicios;

import java.util.ArrayList;
import java.util.List;

import sistemamatriculas.dominio.Matricula;
import sistemamatriculas.excepciones.MatriculaDuplicadaException;

public class ServicioMatricula {

    private List<Matricula> matriculas = new ArrayList<>();

    public void registrarMatricula(Matricula matricula) {

        if (matricula == null) {
            throw new IllegalArgumentException(
                "La matrícula no puede ser nula"
            );
        }

        for (Matricula existente : matriculas) {

            boolean mismoEstudiante =
                existente.getEstudiante().getIdentificacion()
                .equals(matricula.getEstudiante().getIdentificacion());

            boolean mismoCurso =
                existente.getCurso().getCodigo()
                .equals(matricula.getCurso().getCodigo());

            boolean mismoPeriodo =
                existente.getPeriodo().getCodigo()
                .equals(matricula.getPeriodo().getCodigo());

            if (mismoEstudiante && mismoCurso && mismoPeriodo) {
                throw new MatriculaDuplicadaException(
                    "El estudiante ya tiene esta matrícula"
                );
            }
        }

        matricula.registrar();
        matriculas.add(matricula);

        System.out.println("Matrícula registrada correctamente");
    }

    public void confirmarMatricula(Matricula matricula) {

        if (matricula == null) {
            throw new IllegalArgumentException(
                "La matrícula no puede ser nula"
            );
        }

        matricula.confirmar();

        System.out.println("Matrícula confirmada");
    }

    public List<Matricula> consultarMatriculas() {
        return new ArrayList<>(matriculas);
    }
}
