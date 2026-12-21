package chainofresponsibility;

public class AutoResponder extends BaseHandler {
    @Override
    public boolean canHandle(String request) {
        return request.contains("авто");
    }

    @Override
    public void process(String request) {
        System.out.println("[Автоответчик] Здравствуйте! Ваш звонок очень важен для нас. Оставайтесь на линии.");
    }
}