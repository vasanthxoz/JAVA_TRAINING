class Employee {

    String employeeName;

    // Parent constructor
    Employee(String name) {
        employeeName = name;
    }

    void calculateSalary() {
        System.out.println("Salary Calculation");
    }
}

class FullTimeEmployee extends Employee {

    double basicSalary, bonus;

    FullTimeEmployee(String name, double salary, double bonus) {
        super(name);
        basicSalary = salary;
        this.bonus = bonus;
    }

    @Override
    void calculateSalary() {
        double total = basicSalary + bonus;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Full Time");
        System.out.println("Total Salary: " + total);
    }
}

class PartTimeEmployee extends Employee {

    double hoursWorked, hourlyRate;

    PartTimeEmployee(String name, double hours, double rate) {
        super(name);
        hoursWorked = hours;
        hourlyRate = rate;
    }

    @Override
    void calculateSalary() {
        double total = hoursWorked * hourlyRate;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Part Time");
        System.out.println("Total Salary: " + total);
    }
}

public class Details {

    public static void main(String[] args) {

        Employee e;

        e = new FullTimeEmployee("Arun", 30000, 5000);
        e.calculateSalary();

        e = new PartTimeEmployee("Priya", 80, 200);
        e.calculateSalary();
    }
}




