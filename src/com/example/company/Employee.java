package com.example.company;

public class Employee {
    private String name;
    private String id;
    private double basicPay;
    private double allowance;

    public Employee(String name, String id, double basicPay, double allowance) {
        this.name = name;
        this.id = id;
        this.basicPay = basicPay;
        this.allowance = allowance;
    }

    public double calculateSalary() {
        return basicPay + allowance;
    }

    public void showDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Pay: " + basicPay);
        System.out.println("Allowance: " + allowance);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

