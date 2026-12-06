package sistemamatriculas.infraestructura;

import sistemamatriculas.dominio.Notificacion;
import sistemamatriculas.interfaces.CanalNotificacion;

public class NotificacionInterna implements CanalNotificacion {

    @Override
    public void enviarNotificacion(Notificacion notificacion) {

        if (notificacion == null) {
            throw new IllegalArgumentException("La notificación no puede ser nula");
        }

        System.out.println("Notificación enviada: "
                + notificacion.getMensaje());
    }
}
