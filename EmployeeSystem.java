class Employee {
    private String name;
    private String id;
    private double baseSalary;

    Employee(String name, String id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    double calculateSalary() {
        return baseSalary;
    }

    String getName() {
        return name;
    }

    String getId() {
        return id;
    }

    double getBaseSalary() {
        return baseSalary;
    }
}

class Manager extends Employee {
    private double bonus;

    Manager(String name, String id, double baseSalary, double bonus) {
        super(name, id, baseSalary);
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return getBaseSalary() + bonus;
    }
}

class Developer extends Employee {
    private double overtimeHours;
    private static final double OVERTIME_RATE = 25.0;

    Developer(String name, String id, double baseSalary, double overtimeHours) {
        super(name, id, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    @Override
    double calculateSalary() {
        return getBaseSalary() + (overtimeHours * OVERTIME_RATE);
    }
}

public class EmployeeSystem {
    public static void main(String[] args) {
        Employee manager = new Manager("Sarah Lee", "M-101", 4000, 800);
        Employee developer = new Developer("Tom Reyes", "D-205", 3500, 12);

        Employee[] employees = { manager, developer };

        for (Employee employee : employees) {
            System.out.println(employee.getName() + " (" + employee.getId() + ") earns " + employee.calculateSalary());
        }
    }
}
