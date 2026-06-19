class Student {
    private String name;
    private String rollNumber;
    private double[] marks;

    Student(String name, String rollNumber, double[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    String getName() {
        return name;
    }

    void setName(String name) {
        this.name = name;
    }

    String getRollNumber() {
        return rollNumber;
    }

    void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    double[] getMarks() {
        return marks;
    }

    void setMarks(double[] marks) {
        this.marks = marks;
    }

    double calculateAverage() {
        double sum = 0;
        for (double mark : marks) {
            sum += mark;
        }
        return marks.length == 0 ? 0 : sum / marks.length;
    }
}

class GraduateStudent extends Student {
    private String thesisTopic;

    GraduateStudent(String name, String rollNumber, double[] marks, String thesisTopic) {
        super(name, rollNumber, marks);
        this.thesisTopic = thesisTopic;
    }

    void printThesisTitle() {
        System.out.println(getName() + "'s thesis: " + thesisTopic);
    }
}

public class GradeBook {
    public static void main(String[] args) {
        Student undergrad = new Student("Maya Patel", "U-2024", new double[]{88, 92, 79, 95});
        GraduateStudent grad = new GraduateStudent("James Carter", "G-2024", new double[]{90, 85, 93}, "Machine Learning in Healthcare Diagnostics");

        System.out.println(undergrad.getName() + " average: " + undergrad.calculateAverage());

        System.out.println(grad.getName() + " average: " + grad.calculateAverage());
        grad.printThesisTitle();
    }
}
