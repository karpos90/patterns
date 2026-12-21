package decorator;

import proxy.CodeService;

public class LoggingDecorator implements CodeService {
    private final CodeService wrapped;

    public LoggingDecorator(CodeService wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void sendCode(String recipient) {
        System.out.println("Запрос на отправку для: " + recipient);
        wrapped.sendCode(recipient);
    }
}