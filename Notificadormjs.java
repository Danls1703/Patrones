public class Notificadormjs {
    private final Notificacion canal;

    public Notificadormjs(Notificacion canal) {
        this.canal = canal;
    }
    
    public void EnviarNoti(String mensaje) {
        canal.notificar(mensaje);
    }
}