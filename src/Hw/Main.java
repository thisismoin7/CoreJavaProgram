package Hw;

public class Main {

    public static void main(String[] args) {

        // Part Time Employee Object
        PartTimeEmployee p1 =
                new PartTimeEmployee(101, "Moin", 500, 80);

        // Full Time Employee Object
        FullTimeEmployee f1 =
                new FullTimeEmployee(102, "Rahul", 50000);

        // Part Time Employee Details
        System.out.println("----- Part Time Employee -----");

        p1.display();

        System.out.println("Salary: " + p1.calculateSalary());


        // Full Time Employee Details
        System.out.println("\n----- Full Time Employee -----");

        f1.display();

        System.out.println("Salary: " + f1.calculateSalary());


        // Runtime Polymorphism
        System.out.println("\n----- Runtime Polymorphism -----");

        Employee e1 = new PartTimeEmployee(103, "Amit", 400, 50);

        Employee e2 = new FullTimeEmployee(104, "Raj", 60000);

        System.out.println("Part Time Salary: " + e1.calculateSalary());

        System.out.println("Full Time Salary: " + e2.calculateSalary());
    }
}