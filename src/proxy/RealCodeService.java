package proxy;

public class RealCodeService implements CodeService {
    @Override
    public void sendCode(String recipient) {
        System.out.println("Отправка кода на: " + recipient);
    }
}