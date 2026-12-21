package strategy;

public class CallSender implements CodeSender {
    @Override
    public void send() {
        System.out.println("Код будет роботом продиктован по телефону");
    }
}