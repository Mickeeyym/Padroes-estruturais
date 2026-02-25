package application;

interface Notificacao {
 String enviar();
}

class Email implements Notificacao {
 public String enviar() {
     return "Enviando Email";
 }
}

abstract class NotificacaoDecorator implements Notificacao {
 protected Notificacao notificacao;

 public NotificacaoDecorator(Notificacao notificacao) {
     this.notificacao = notificacao;
 }

 public String enviar() {
     return notificacao.enviar();
 }
}


class NotificacaoComLog extends NotificacaoDecorator {

 public NotificacaoComLog(Notificacao notificacao) {
     super(notificacao);
 }

 public String enviar() {
     return super.enviar() + " + Registrando log da operação";
 }
}


public class Main {
 public static void main(String[] args) {
     Notificacao email = new Email();
     Notificacao emailComLog = new NotificacaoComLog(email);

     System.out.println(emailComLog.enviar());
 }
}
