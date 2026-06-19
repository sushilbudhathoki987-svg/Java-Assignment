class SmartDevice {
    String brand;
    String model;

    SmartDevice(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    void turnOn() {
        System.out.println(brand + " " + model + " is turning on.");
    }

    void turnOff() {
        System.out.println(brand + " " + model + " is turning off.");
    }
}

class SmartPhone extends SmartDevice {
    SmartPhone(String brand, String model) {
        super(brand, model);
    }

    @Override
    void turnOn() {
        System.out.println(brand + " " + model + " phone unlocking and lighting up the screen.");
    }

    @Override
    void turnOff() {
        System.out.println(brand + " " + model + " phone going to sleep mode.");
    }
}

class SmartWatch extends SmartDevice {
    SmartWatch(String brand, String model) {
        super(brand, model);
    }

    @Override
    void turnOn() {
        System.out.println(brand + " " + model + " watch face lighting up.");
    }

    @Override
    void turnOff() {
        System.out.println(brand + " " + model + " watch dimming to standby.");
    }
}

public class SmartDevices {
    public static void main(String[] args) {
        SmartDevice phone = new SmartPhone("Samsung", "Galaxy S24");
        SmartDevice watch = new SmartWatch("Apple", "Watch Series 9");

        SmartDevice[] devices = { phone, watch };

        for (SmartDevice device : devices) {
            device.turnOn();
            device.turnOff();
        }
    }
}
