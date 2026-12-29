package Hw;

public class PartTimeEmployee extends Employee {

    int hourlyCost;
    int hours;

    public PartTimeEmployee(int employeeId, String employeeName,
                            int hourlyCost, int hours) {

        super(employeeId, employeeName);

        this.hourlyCost = hourlyCost;
        this.hours = hours;
    }

    @Override
    double calculateSalary() {

        return hourlyCost * hours;
    }
}