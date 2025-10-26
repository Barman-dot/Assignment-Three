/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CLICK
 */
abstract class Employee {
    String name;
    abstract double calculateSalary();
    abstract void displayInfo();
}

class Manager extends Employee {
    double baseSalary = 80000;

    Manager(String name) {
        this.name = name;
    }

    double calculateSalary() {
        return baseSalary + 20000; // Bonus
    }

    void displayInfo() {
        System.out.println("Manager Name: " + name + ", Salary: $" + calculateSalary());
    }
}

class Programmer extends Employee {
    double baseSalary = 50000;

    Programmer(String name) {
        this.name = name;
    }

    double calculateSalary() {
        return baseSalary + 10000; // Bonus
    }

    void displayInfo() {
        System.out.println("Programmer Name: " + name + ", Salary: $" + calculateSalary());
    }
}

public class TestEmployee {
    public static void main(String[] args) {
        Employee m = new Manager("Kaushik");
        Employee p = new Programmer("Rahim");

        m.displayInfo();
        p.displayInfo();
    }
}
