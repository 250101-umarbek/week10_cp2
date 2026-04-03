import java.io.PrintWriter;
import java.io.IOException;

public class PayrollSystem {
    public static void main(String[] args) {
        Employee[] staff = {
                new FullTimeEmployee("Akbar", "FT01", 60000),
                new FullTimeEmployee("Bobir", "FT02", -500),
                new PartTimeEmployee("Charos", "PT01", 20.0, 80),
                new CommissionEmployee("Dilbar", "CE01", 2000, 10000, 0.10),
                new CommissionEmployee("Eshmat", "CE02", 2000, 5000, 1.5)
        };

        double totalPayroll = 0;

        System.out.println("--- Current Month Payroll Processing ---");
        for (Employee e : staff) {
            totalPayroll += e.printPaySlip();
        }

        try (PrintWriter writer = new PrintWriter("payroll_report.txt")) {
            writer.println("Payroll Summary Report");
            writer.println("=======================");
            writer.printf("Total Valid Monthly Payroll: $%.2f%n", totalPayroll);
            writer.println("Status: Processed successfully.");
            System.out.println("\nSummary written to payroll_report.txt");
        } catch (IOException e) {
            System.out.println("Error writing report: " + e.getMessage());
        }
    }
}