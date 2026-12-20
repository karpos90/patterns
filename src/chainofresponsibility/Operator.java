package chainofresponsibility;

public class Operator extends BaseHandler {
    @Override
    public boolean canHandle(String request) {
        return request.contains("оператор");
    }

    @Override
    public void process(String request) {
        System.out.println("[Оператор] Добрый день! Чем могу помочь?");
    }
}