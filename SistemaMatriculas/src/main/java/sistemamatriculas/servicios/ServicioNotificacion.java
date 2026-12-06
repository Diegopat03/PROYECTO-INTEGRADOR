package sistemamatriculas.servicios;

import sistemamatriculas.dominio.Notificacion;
import sistemamatriculas.interfaces.CanalNotificacion;

public class ServicioNotificacion {

    private CanalNotificacion canal;

    public ServicioNotificacion(CanalNotificacion canal) {
        if (canal == null) {
            throw new IllegalArgumentException("El canal es obligatorio");
        }

        this.canal = canal;
    }

    public void enviar(Notificacion notificacion) {
        canal.enviarNotificacion(notificacion);
    }
}
