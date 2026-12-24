package com.capgemini.training.controlflow.Level2;

import java.util.Scanner;

class EmployeeBonus {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare bonus percentage
        double bonusPercentage = 5.0;

        // Get employee salary and years of service
        System.out.println("Enter employee salary:");
        double salary = input.nextDouble();

        System.out.println("Enter years of service:");
        int yearsOfService = input.nextInt();

        // Initialize bonus amount
        double bonusAmount = 0.0;

        // Calculate bonus for employees with more than 5 years of service
        if (salary >= 0 && yearsOfService >= 0) {

            if (yearsOfService > 5) {
                bonusAmount = salary * bonusPercentage / 100;
            }

            // Display bonus amount
            System.out.println("Employee Bonus: " + bonusAmount);

        } else {
            System.out.println("Invalid salary or years of service.");
        }

        // Close Scanner
        input.close();
    }
}