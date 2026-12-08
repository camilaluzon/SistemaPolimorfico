package notificaciones.modelo;

public class NotificacionSMS extends Notificacion {
    private String numeroReminente;

    public NotificacionSMS(String destinatario, String mensaje, String numeroReminente) {
        super(destinatario, mensaje);
        this.numeroReminente = numeroReminente;
    }

    @Override
    public String enviar() {
        return mostrarInformacion() + " Numero de Reminente: " + numeroReminente;
    }


}
