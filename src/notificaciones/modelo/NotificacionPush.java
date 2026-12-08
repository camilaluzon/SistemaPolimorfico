package notificaciones.modelo;

public class NotificacionPush extends Notificacion {
    private String aplicacionOrigen;

    public NotificacionPush(String destinatario, String mensaje, String aplicacionOrigen) {
        super(destinatario, mensaje);
        this.aplicacionOrigen = aplicacionOrigen;
    }

    @Override
    public String enviar() {
        return mostrarInformacion() + " Aplicacion de Origen: " + aplicacionOrigen;
    }
}
