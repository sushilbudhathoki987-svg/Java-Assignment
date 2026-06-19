class Device {
    String deviceName;

    Device(String deviceName) {
        this.deviceName = deviceName;
    }

    void operate() {
        System.out.println(deviceName + " is operating.");
    }
}

class Light extends Device {
    Light(String deviceName) {
        super(deviceName);
    }

    @Override
    void operate() {
        System.out.println(deviceName + " is now turned on and lighting up the room.");
    }
}

class Thermostat extends Device {
    private int targetTemperature;

    Thermostat(String deviceName, int targetTemperature) {
        super(deviceName);
        this.targetTemperature = targetTemperature;
    }

    @Override
    void operate() {
        System.out.println(deviceName + " is set to " + targetTemperature + " degrees.");
    }
}

class SecurityCamera extends Device {
    SecurityCamera(String deviceName) {
        super(deviceName);
    }

    @Override
    void operate() {
        System.out.println(deviceName + " started recording.");
    }
}

public class SmartHomeSystem {
    public static void main(String[] args) {
        Device[] devices = {
            new Light("Living Room Light"),
            new Thermostat("Hallway Thermostat", 72),
            new SecurityCamera("Front Door Camera")
        };

        for (Device device : devices) {
            device.operate();
        }
    }
}
