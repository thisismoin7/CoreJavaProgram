package Hw;

public class FullTimeEmployee extends Employee {

    double monthlySalary;

    public FullTimeEmployee(int employeeId, String employeeName,
                            double monthlySalary) {

        super(employeeId, employeeName);

        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculateSalary() {

        double bonus = monthlySalary * 4 / 100;

        return monthlySalary + bonus;
    }
}