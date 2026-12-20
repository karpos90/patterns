package chainofresponsibility;

public class VoiceMail extends BaseHandler {
    @Override
    public boolean canHandle(String request) {
        return true;
    }

    @Override
    public void process(String request) {
        System.out.println("[Голосовая почта] К сожалению, все операторы заняты. Оставьте сообщение после сигнала.");
    }
}