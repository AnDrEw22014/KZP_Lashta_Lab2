package KI_305_Lashta_Lab2;

public class Main {
    public static void main(String[] args) {
        try (Phone phone = new Phone(new Screen(6.5, "OLED"),
                                     new Battery(5000),
                                     new SimCard("Kyivstar", "+380971234567"))) {
            phone.turnOn();
            phone.showInfo();
            phone.call("+380631112233");
            phone.removeSim();
            phone.call("+380631112233");
            phone.chargePhone();
            phone.turnOff();
            // немає phone.close() — закриття відбудеться автоматично
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
