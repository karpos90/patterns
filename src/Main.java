import adapter.Client;
import adapter.CodeAdapter;
import adapter.OldCodeService;
import builder.Car;
import chainofresponsibility.AutoResponder;
import chainofresponsibility.Handler;
import chainofresponsibility.Operator;
import chainofresponsibility.VoiceMail;
import decorator.LoggingDecorator;
import decorator.TimingDecorator;
import proxy.CodeService;
import proxy.CodeServiceProxy;
import proxy.RealCodeService;
import strategy.*;

public class Main {

    public static void main(String[] args) {

        /**
         * Паттерн Билдер
         */
        Car.Builder builder = new Car.Builder();

        Car car = builder.brand("Toyota")
                .model("Camry")
                .year(2022)
                .color("Red")
                .speed(200)
                .build();

        System.out.println(car);

        /**
         * Паттерн стратегия
         */
        System.out.println("=== Паттерн Стратегия===");
        CodeContext sender = new CodeContext();

        sender.setStrategy(new EmailSender());
        sender.sendCode();

        sender.setStrategy(new CallSender());
        sender.sendCode();

        sender.setStrategy(new SmsSender());
        sender.sendCode();

        /**
         * Паттерн цепочка обязанностей
         */
        System.out.println("=== Паттерн Адаптер===");
        Handler auto = new AutoResponder();
        Handler operator = new Operator();
        Handler voiceMail = new VoiceMail();

        auto.setNext(operator).setNext(voiceMail);

        auto.handle("звонок: авто");
        auto.handle("звонок: оператор");
        auto.handle("звонок: срочный");

        /**
         * Паттерн прокси
         */
        System.out.println("=== Паттерн Прокси===");
        CodeService real = new RealCodeService();
        CodeService proxy = new CodeServiceProxy(real);

        proxy.sendCode("+79991112233");
        real.sendCode("+79994445566");

        /**
         * Паттерн декоратор
         */
        System.out.println("=== Паттерн Декоратор===");
        CodeService base = new RealCodeService();
        CodeService decorated = new TimingDecorator(new LoggingDecorator(base));

        decorated.sendCode("+79991112233");
        base.sendCode("+79994445566");

        /**
         * Паттерн адаптер
         */
        System.out.println("=== Паттерн Адаптер===");
        OldCodeService oldService = new OldCodeService();
        CodeService adapter = new CodeAdapter(oldService);
        Client client = new Client(adapter);

        client.requestCode("+79991112233");
    }
}
