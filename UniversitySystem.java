class Person {
    private String name;
    private String id;

    Person(String name, String id) {
        this.name = name;
        this.id = id;
    }

    String getName() {
        return name;
    }

    void setName(String name) {
        this.name = name;
    }

    String getId() {
        return id;
    }

    void setId(String id) {
        this.id = id;
    }

    void getRoleDetails() {
        System.out.println(name + " (ID: " + id + ") - Role not specified.");
    }
}

class UniStudent extends Person {
    private String program;

    UniStudent(String name, String id, String program) {
        super(name, id);
        this.program = program;
    }

    @Override
    void getRoleDetails() {
        System.out.println(getName() + " (ID: " + getId() + ") - Student enrolled in " + program);
    }
}

class Teacher extends Person {
    private String subject;

    Teacher(String name, String id, String subject) {
        super(name, id);
        this.subject = subject;
    }

    @Override
    void getRoleDetails() {
        System.out.println(getName() + " (ID: " + getId() + ") - Teacher of " + subject);
    }
}

class Admin extends Person {
    private String department;

    Admin(String name, String id, String department) {
        super(name, id);
        this.department = department;
    }

    @Override
    void getRoleDetails() {
        System.out.println(getName() + " (ID: " + getId() + ") - Admin staff in " + department);
    }
}

public class UniversitySystem {
    public static void main(String[] args) {
        Person[] people = {
            new UniStudent("Olivia Grant", "S-3301", "Computer Science"),
            new Teacher("Mr. Daniel Wood", "T-115", "Mathematics"),
            new Admin("Karen Mills", "A-009", "Registrar's Office")
        };

        for (Person person : people) {
            person.getRoleDetails();
        }
    }
}
