public class Main {
    public static void main(String[] args) {
        
    Notificadormjs notificadorEmail = new Notificadormjs(new Email());
    notificadorEmail.EnviarNoti("¡Hola desde el email!");

    System.out.println ("----------");

    Notificadormjs notificadormjs = new Notificadormjs(new SMS());
    notificadormjs.EnviarNoti("¡Hola desde el telefono!");

    System.out.println ("-----------");

    }
}