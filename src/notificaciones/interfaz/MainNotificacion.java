package notificaciones.interfaz;

import notificaciones.modelo.*;

public class MainNotificacion {
    static void main() {
        Notificacion n1 = new NotificacionEmail(
                "ana@correo.com", "Entrega aprobada", "Resultado");
        Notificacion n2 = new NotificacionSMS(
                "0999999999", "Sistema", "Codigo: 1234");
        Notificacion n3 = new NotificacionPush(
                "usuario01", "Nueva version disponible", "AppMovil");

        GestorNotificacion gestor = new GestorNotificacion();
        gestor.agregar(n1);
        gestor.agregar(n2);
        gestor.agregar(n3);
        System.out.println(gestor.enviarTodas());
    }
}
