package notificaciones.modelo;

public class NotificacionSMS extends Notificacion {
    private int numeroReminente;

    public NotificacionSMS(String destinatario, String mensaje, int numeroReminente) {
        super(destinatario, mensaje);
        this.numeroReminente = numeroReminente;
    }

    @Override
    public String enviar() {
        return "";
    }
}
