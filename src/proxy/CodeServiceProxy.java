package proxy;

public class CodeServiceProxy implements CodeService {
    private final CodeService realService;

    public CodeServiceProxy(CodeService realService) {
        this.realService = realService;
    }

    @Override
    public void sendCode(String recipient) {
        // Своё поведение прокси
        System.out.println("Получен запрос на отправку для: " + recipient);
        realService.sendCode(recipient);
    }
}