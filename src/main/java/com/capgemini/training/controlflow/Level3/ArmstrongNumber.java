package com.capgemini.training.controlflow.Level3;

import java.util.Scanner;

class ArmstrongNumber {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.println("Enter a number:");
        int number = input.nextInt();

        // Store original number
        int originalNumber = number;

        // Initialize sum
        int sum = 0;

        // Check whether number is positive
        if (number >= 0) {

            // Access each digit using while loop
            while (number != 0) {

                // Get last digit
                int digit = number % 10;

                // Calculate cube of digit
                int cube = digit * digit * digit;

                // Add cube to sum
                sum = sum + cube;

                // Remove last digit
                number = number / 10;
            }

            // Compare sum with original number
            if (sum == originalNumber) {
                System.out.println(originalNumber + " is an Armstrong Number");
            } else {
                System.out.println(originalNumber + " is not an Armstrong Number");
            }

        } else {
            System.out.println("Please enter a non-negative integer.");
        }

        // Close Scanner
        input.close();
    }
}