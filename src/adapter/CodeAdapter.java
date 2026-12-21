package adapter;

import proxy.CodeService;

public class CodeAdapter implements CodeService {
    private final OldCodeService oldService;

    public CodeAdapter(OldCodeService oldService) {
        this.oldService = oldService;
    }

    @Override
    public void sendCode(String recipient) {
        String code = "123456";
        System.out.println("Получен запрос на отправку для: " + recipient);
        oldService.sendSmsCode(recipient, code);
    }
}