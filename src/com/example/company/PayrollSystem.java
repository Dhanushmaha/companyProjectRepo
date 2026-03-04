package com.example.company;

import java.util.Scanner;

public class PayrollSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Basic Pay: ");
        double basicPay = scanner.nextDouble();

        System.out.print("Enter Allowance: ");
        double allowance = scanner.nextDouble();

        Employee emp = new Employee(name, id, basicPay, allowance);

        System.out.println("\n--- Employee Details ---");
        emp.showDetails();

        scanner.close();
    }
}
