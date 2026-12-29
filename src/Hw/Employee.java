package Hw;

public class Employee {

    int employeeId;
    String employeeName;

    public Employee(int employeeId, String employeeName) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;

    }

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
    }

	double calculateSalary() {
		return 0;
	}
}