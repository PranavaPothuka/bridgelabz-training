package com.capgemini.training.controlflow.Level3;

import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get first number
        System.out.println("Enter first number:");
        double first = input.nextDouble();

        // Get second number
        System.out.println("Enter second number:");
        double second = input.nextDouble();

        // Get operator
        System.out.println("Enter operator (+, -, *, /):");
        String op = input.next();

        // Initialize result
        double result = 0;

        // Perform operation using switch case
        switch (op) {

            case "+":
                result = first + second;
                System.out.println("Addition: " + result);
                break;

            case "-":
                result = first - second;
                System.out.println("Subtraction: " + result);
                break;

            case "*":
                result = first * second;
                System.out.println("Multiplication: " + result);
                break;

            case "/":

                // Check division by zero
                if (second != 0) {
                    result = first / second;
                    System.out.println("Division: " + result);
                } else {
                    System.out.println("Cannot divide by zero.");
                }
                break;

            default:
                System.out.println("Invalid Operator");
        }

        // Close Scanner
        input.close();
    }
}