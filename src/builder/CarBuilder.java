package builder;

/**
 * Интерфейс для работы с автомобилем
 */
public interface CarBuilder {
    /**
     * Метод создает автомобиль по заданным полям
     *
     * @return объект Сar - автомобиль
     */
    Car createCar();
}
