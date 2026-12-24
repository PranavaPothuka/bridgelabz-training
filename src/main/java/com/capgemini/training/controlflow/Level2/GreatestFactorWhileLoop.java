package com.capgemini.training.controlflow.Level2;

import java.util.Scanner;

class GreatestFactorWhileLoop {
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

            // Initialize counter from number - 1
            int counter = number - 1;

            // Iterate backwards using while loop
            while (counter >= 1) {

                // Check whether counter is a factor
                if (number % counter == 0) {

                    // Assign counter to greatest factor
                    greatestFactor = counter;

                    // Stop the loop after finding the greatest factor
                    break;
                }

                // Decrement counter
                counter--;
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