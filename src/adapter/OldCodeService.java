package adapter;

public class OldCodeService {
    public void sendSmsCode(String phone, String code) {
        System.out.println("Отправка SMS-кода " + code + " на номер: " + phone);
    }
}