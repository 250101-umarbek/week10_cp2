import java.io.PrintWriter;

abstract class Employee {
    protected String name;
    protected String id;

    public Employee(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public abstract double calculateMonthlySalary() throws InvalidSalaryException;

    public double printPaySlip() {
        try {
            double salary = calculateMonthlySalary();
            System.out.printf("Employee: %-15s | ID: %-5s | Monthly Pay: $%.2f%n", name, id, salary);
            return salary;
        } catch (InvalidSalaryException e) {
            System.out.printf("Employee: %-15s | ID: %-5s | ERROR: %s%n", name, id, e.getMessage());
            return 0;
        }
    }
}

class FullTimeEmployee extends Employee {
    private double annualSalary;

    public FullTimeEmployee(String name, String id, double annualSalary) {
        super(name, id);
        this.annualSalary = annualSalary;
    }

    @Override
    public double calculateMonthlySalary() throws InvalidSalaryException {
        if (annualSalary <= 0) throw new InvalidSalaryException("Annual salary must be positive.");
        return annualSalary / 12;
    }
}

class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(String name, String id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateMonthlySalary() throws InvalidSalaryException {
        if (hourlyRate <= 0 || hoursWorked < 0) throw new InvalidSalaryException("Invalid rates/hours.");
        return hourlyRate * hoursWorked;
    }
}

class CommissionEmployee extends Employee {
    private double baseSalary, salesAmount, commissionRate;

    public CommissionEmployee(String name, String id, double base, double sales, double rate) {
        super(name, id);
        this.baseSalary = base;
        this.salesAmount = sales;
        this.commissionRate = rate;
    }

    @Override
    public double calculateMonthlySalary() throws InvalidSalaryException {
        if (commissionRate < 0 || commissionRate > 1) throw new InvalidSalaryException("Rate must be 0-1.");
        return baseSalary + (salesAmount * commissionRate);
    }
}