package notificaciones.modelo;

public abstract class Notificacion {
    private String destinatario;
    private String mensaje;

    public Notificacion(String destinatario, String mensaje) {
        this.destinatario = destinatario;
        this.mensaje = mensaje;
    }

    public abstract String enviar();

    public String mostrarInformacion() {
        return "Para: " + destinatario + " - Mensaje: " + mensaje;
    }

}
