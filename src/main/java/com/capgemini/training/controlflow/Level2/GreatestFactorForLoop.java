package com.capgemini.training.controlflow.Level2;

import java.util.Scanner;

class GreatestFactorForLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.println("Enter a positive integer:");
        int number = input.nextInt();

        // Initialize greatest factor
        int greatestFactor = 1;

        // Check whether the number is positive
        if (number > 1) {

            // Iterate backwards from number - 1 to 1
            for (int i = number - 1; i >= 1; i--) {

                // Check whether i is a factor of the number
                if (number % i == 0) {

                    // Assign the greatest factor
                    greatestFactor = i;

                    // Stop the loop after finding the greatest factor
                    break;
                }
            }

            // Display greatest factor
            System.out.println("Greatest Factor: " + greatestFactor);

        } else if (number == 1) {
            System.out.println("Greatest Factor: " + greatestFactor);

        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}