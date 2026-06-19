class Patient {
    private String name;
    private int age;

    Patient(String name, int age) {
        this.name = name;
        this.age = age;
    }

    String getName() {
        return name;
    }

    void setName(String name) {
        this.name = name;
    }

    int getAge() {
        return age;
    }

    void setAge(int age) {
        this.age = age;
    }

    void getTreatmentPlan() {
        System.out.println(name + " has a general treatment plan pending review.");
    }
}

class InPatient extends Patient {
    private String roomNumber;

    InPatient(String name, int age, String roomNumber) {
        super(name, age);
        this.roomNumber = roomNumber;
    }

    String getRoomNumber() {
        return roomNumber;
    }

    void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override
    void getTreatmentPlan() {
        System.out.println(getName() + " (Room " + roomNumber + "): admitted for full inpatient care with daily monitoring.");
    }
}

class OutPatient extends Patient {
    private String appointmentDate;

    OutPatient(String name, int age, String appointmentDate) {
        super(name, age);
        this.appointmentDate = appointmentDate;
    }

    String getAppointmentDate() {
        return appointmentDate;
    }

    void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    @Override
    void getTreatmentPlan() {
        System.out.println(getName() + ": scheduled follow-up on " + appointmentDate + " for outpatient checkup.");
    }
}

public class HospitalRecords {
    public static void main(String[] args) {
        Patient inPatient = new InPatient("Linda Brooks", 64, "204B");
        Patient outPatient = new OutPatient("Marcus Diaz", 29, "2026-07-10");

        inPatient.getTreatmentPlan();
        outPatient.getTreatmentPlan();
    }
}
