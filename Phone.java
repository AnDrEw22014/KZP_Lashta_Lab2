package KI_305_Lashta_Lab2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Closeable;

/**
 * Клас Phone моделює телефон з його складовими частинами.
 * @author Lashta
 * @version 1.1
 */
public class Phone implements Closeable {
    private Screen screen;
    private Battery battery;
    private SimCard sim;
    private PrintWriter log;

    // Конструктор з усіма параметрами
    public Phone(Screen screen, Battery battery, SimCard sim) throws IOException {
        this.screen = screen;
        this.battery = battery;
        this.sim = sim;
        this.log = new PrintWriter(new BufferedWriter(new FileWriter("phone_log.txt", true)), true);
        writeLog("Телефон створено");
    }

    // Конструктор без SIM-карти
    public Phone(Screen screen, Battery battery) throws IOException {
        this(screen, battery, null);
    }

    private synchronized void writeLog(String message) {
        if (log != null) {
            log.println(message);
        }
    }

    public void turnOn() {
        if (battery.getCharge() > 0) {
            System.out.println("Телефон увімкнено!");
            writeLog("Телефон увімкнено");
        } else {
            System.out.println("Батарея розряджена!");
            writeLog("Не вдалося увімкнути телефон - розряджена батарея");
        }
    }

    public void turnOff() {
        System.out.println("Телефон вимкнено!");
        writeLog("Телефон вимкнено");
    }

    public void call(String number) {
        if (sim != null && battery.getCharge() > 0) {
            System.out.println("Дзвінок на номер " + number + "...");
            writeLog("Дзвінок на номер " + number);
            battery.discharge(5);
        } else {
            System.out.println("Неможливо здійснити дзвінок!");
            writeLog("Спроба дзвінка без SIM або з розрядженою батареєю");
        }
    }

    public void sendSMS(String number, String text) {
        if (sim != null && battery.getCharge() > 0) {
            System.out.println("Відправлено SMS на " + number + ": " + text);
            writeLog("Відправлено SMS на " + number + ": " + text);
            battery.discharge(2);
        } else {
            System.out.println("Не вдалось відправити SMS (немає SIM або батарея порожня)");
            writeLog("Спроба відправити SMS неуспішна");
        }
    }

    public void takePhoto() {
        System.out.println("Зроблено фото!");
        writeLog("Зроблено фото");
        battery.discharge(3);
    }

    public void chargePhone() {
        battery.recharge();
        System.out.println("Телефон заряджено!");
        writeLog("Телефон повністю заряджено");
    }

    public void insertSim(SimCard sim) {
        this.sim = sim;
        writeLog("Вставлено SIM-карту: " + (sim != null ? sim.getNumber() : "null"));
    }

    public void removeSim() {
        writeLog("SIM-карту видалено");
        this.sim = null;
    }

    public void showInfo() {
        String info = "Телефон: екран " + screen.getSize() + "\" " + screen.getType() +
                ", батарея " + battery.getCapacity() + "mAh, заряд: " + battery.getCharge() + "%" +
                ", SIM: " + (sim != null ? sim.getOperator() + " (" + sim.getNumber() + ")" : "немає");
        System.out.println(info);
        writeLog("Виведено інформацію про телефон");
    }

    public void reboot() {
        writeLog("Ребут телефону...");
        turnOff();
        turnOn();
        writeLog("Ребут завершено");
    }

    @Override
    public void close() {
        writeLog("Роботу з телефоном завершено");
        if (log != null) {
            log.close();
            log = null;
        }
    }
}
