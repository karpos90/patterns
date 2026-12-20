package adapter;

import proxy.CodeService;

public class Client {
    private final CodeService codeService;

    public Client(CodeService codeService) {
        this.codeService = codeService;
    }

    public void requestCode(String recipient) {
        System.out.println("Прошу отправить код для: " + recipient);
        codeService.sendCode(recipient);
    }
}