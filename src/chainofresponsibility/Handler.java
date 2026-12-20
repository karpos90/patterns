package chainofresponsibility;

/**
 * Интерфейс для обработки входящих событий
 */
public interface Handler {
    /**
     * Метод для связывание запросов, устанавливает следующее звено для обработки
     *
     * @param next - следующий обработчик
     *
     * @return переданный next-обработчик для поддержки цепочки вызовов
     */
    Handler setNext(Handler next);

    /**
     * Метод для обработки входящего запроса
     *
     * @param request - входящий запрос
     */
    void handle(String request);

    /**
     * Метод для проверки, может ли обработчик обработать входящих запрос
     *
     * @param request - входящий запрос для обработки
     *
     * @return true - если запрос можно обработать, false - если нельзя
     */
    boolean canHandle(String request);

    /**
     * Метод для обработки входящего запроса в случаи успеха
     *
     * @param request - входящий запрос для обработки
     */
    void process(String request);
}