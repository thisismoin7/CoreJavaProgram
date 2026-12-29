package com.classes.object.demo;

import java.util.Scanner;

public class Encapsulation {

    int rollno;
    String name;
    int marks;

    Scanner sc = new Scanner(System.in);

    Student s1 = new Student();

    public void display() {

        System.out.println("Enter Rollno");
        rollno = sc.nextInt();

        System.out.println("Enter Name");
        name = sc.next();

        System.out.println("Enter Marks");
        marks = sc.nextInt();

        // Setting values using setters
        s1.setRollno(rollno);
        s1.setName(name);
        s1.setmarks(marks);

        // Getting values using getters
        System.out.println("The Rollno Is " + s1.getRollno());
        System.out.println("The Name Is " + s1.getName());
        System.out.println("The Marks Is " + s1.getMarks());

    }

    public static void main(String[] args) {

        Encapsulation ed = new Encapsulation();

        ed.display();

    }
}