package builder;

public class CarBuilderImpl implements CarBuilder{

    @Override
    public Car createCar() {
        Car.Builder builder = new Car.Builder();
        return builder.brand("BMW")
                .model("M5")
                .speed(200)
                .year(2024)
                .color("pink")
                .build();
    }
}
