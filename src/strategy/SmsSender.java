package strategy;

public class SmsSender implements CodeSender {
    @Override
    public void send() {
        System.out.println("Код отправлен по смс");
    }
}