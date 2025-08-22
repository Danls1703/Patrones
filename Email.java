public class Email implements Notificacion {
@Override
public void notificar (String mensaje) {
    System.out.println("Enviando el Email: " + mensaje);
    }    
}