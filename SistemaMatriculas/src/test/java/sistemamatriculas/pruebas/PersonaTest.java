package sistemamatriculas.pruebas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import sistemamatriculas.dominio.Estudiante;
import sistemamatriculas.dominio.Administrador;

public class PersonaTest {

    @Test
    void crearEstudianteCorrectamente() {
        Estudiante estudiante = new Estudiante(
            "EST01", "Carlos Perez", "carlos@gmail.com"
        );

        assertEquals("EST01", estudiante.getIdentificacion());
        assertEquals("Carlos Perez", estudiante.getNombre());
        assertEquals("carlos@gmail.com", estudiante.getCorreo());
    }

    @Test
    void crearAdministradorCorrectamente() {
        Administrador administrador = new Administrador(
            "ADM01", "Juan Lopez", "juan01"
        );

        assertEquals("ADM01", administrador.getIdentificacion());
        assertEquals("Juan Lopez", administrador.getNombre());
        assertEquals("juan01", administrador.getUsuario());
    }

    @Test
    void estudianteNoPuedeTenerNombreVacio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Estudiante("EST01", "", "carlos@gmail.com");
        });
    }

    @Test
    void estudianteNoPuedeTenerCorreoVacio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Estudiante("EST01", "Carlos Perez", "");
        });
    }
}
