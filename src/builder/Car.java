package builder;

/**
 * Класс описывающий автомобиль
 */
public class Car {
    /**
     * Максимальная скорость автомобиля
     */
    private int speed;
    /**
     * Модель автомобиля
     */
    private String model;
    /**
     * Бренд автомобиля
     */
    private String brand;
    /**
     * Год выпуска автомобиля
     */
    private int year;
    /**
     * Цвет автомобиля
     */
    private String color;

    public Car(Builder builder) {
        this.speed = builder.speed;
        this.model = builder.model;
        this.brand = builder.brand;
        this.year = builder.year;
        this.color = builder.color;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Car{" +
                "speed=" + speed +
                ", model='" + model + '\'' +
                ", brand='" + brand + '\'' +
                ", year=" + year +
                ", color='" + color + '\'' +
                '}';
    }


    public static class Builder {
        private int speed;
        private String model;
        private String brand;
        private int year;
        private String color;


        public Builder brand(String brand) {
            if (brand == null || brand.isBlank()) {
                throw new IllegalArgumentException("brand не может быть пустым");
            }
            this.brand = brand;
            return this;
        }

        public Builder model(String model) {
            if (model == null || model.isBlank()) {
                throw new IllegalArgumentException("model не может быть пустым");
            }
            this.model = model;
            return this;
        }

        public Builder year(int year) {
            if (year < 1900 || year > 2030) {
                throw new IllegalArgumentException("year должен быть в диапазоне [1900, 2030]");
            }
            this.year = year;
            return this;
        }

        public Builder color(String color) {
            if (color == null || color.isBlank()) {
                throw new IllegalArgumentException("color не может быть пустым");
            }
            this.color = color;
            return this;
        }

        public Builder speed(int speed) {
            if (speed < 0 || speed > 300) {
                throw new IllegalArgumentException("скорость автомобиля должна быть в диапазоне [0, 300]");
            }
            this.speed = speed;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }
}


