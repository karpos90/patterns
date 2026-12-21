package decorator;

import proxy.CodeService;

public class TimingDecorator implements CodeService {
    private final CodeService wrapped;

    public TimingDecorator(CodeService wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void sendCode(String recipient) {
        System.out.println("Начало отправки для: " + recipient);
        wrapped.sendCode(recipient);
        System.out.println("Завершение отправки для: " + recipient);
    }
}