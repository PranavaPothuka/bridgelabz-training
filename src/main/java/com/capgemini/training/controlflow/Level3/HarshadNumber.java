package com.capgemini.training.controlflow.Level3;

import java.util.Scanner;

class HarshadNumber {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.println("Enter a positive integer:");
        int number = input.nextInt();

        // Store original number
        int originalNumber = number;

        // Initialize sum
        int sum = 0;

        // Check whether number is positive
        if (number > 0) {

            // Find sum of digits using while loop
            while (number != 0) {

                // Get last digit
                int digit = number % 10;

                // Add digit to sum
                sum = sum + digit;

                // Remove last digit
                number = number / 10;
            }

            // Check divisibility by sum of digits
            if (originalNumber % sum == 0) {
                System.out.println(originalNumber + " is a Harshad Number");
            } else {
                System.out.println(originalNumber + " is not a Harshad Number");
            }

        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}