package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program calculates an employee's bonus based on years of service.
class EmployeeBonus {
    public static void main(String[] args) {

        // Taking salary and years of service as input.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Initializing the bonus amount to zero.
        double bonus = 0.0;

        // Giving a 5 percent bonus to employees with more than 5 years.
        if (yearsOfService > 5) {
            bonus = salary * 5 / 100;
        }

        // Displaying the employee's bonus amount.
        System.out.println("Employee bonus amount: " + bonus);

        input.close();
    }
}
