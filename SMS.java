public class SMS implements Notificacion {
@Override
public void notificar (String mensaje) {
    System.out.println("Enviando el MJS: " + mensaje);
    }    
}