package proxy;

/**
 * Интерфейс для работы с отправкой кода
 */
public interface CodeService {
    /**
     * Метод для отправки кода по номеру
     */
    void sendCode(String recipient);
}