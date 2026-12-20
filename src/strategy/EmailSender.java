package strategy;

public class EmailSender implements CodeSender {
    @Override
    public void send() {
        System.out.println("Код отправлен на почту");
    }
}