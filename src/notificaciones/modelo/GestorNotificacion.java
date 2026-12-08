package notificaciones.modelo;

import java.util.ArrayList;

public class GestorNotificacion {
    private ArrayList<Notificacion> notificaciones;

    public GestorNotificacion() {
        notificaciones = new ArrayList<>();
    }

    public void agregar(Notificacion notificacion) {
        notificaciones.add(notificacion);
    }

    public String enviarTodas() {
        String resultado = "";
        for (Notificacion n : notificaciones) {
            resultado += n.enviar() + "\n";
        }
        return resultado;
    }

}
