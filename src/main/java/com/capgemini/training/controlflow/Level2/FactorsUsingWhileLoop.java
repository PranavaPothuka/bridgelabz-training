package com.capgemini.training.controlflow.Level2;

import java.util.Scanner;

class FactorsUsingWhileLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.println("Enter a positive integer:");
        int number = input.nextInt();

        // Check whether the number is positive
        if (number > 0) {

            // Initialize counter
            int counter = 1;

            // Iterate until counter reaches the given number
            while (counter <= number) {

                // Check whether counter is a factor
                if (number % counter == 0) {
                    System.out.println(counter);
                }

                // Increment counter
                counter++;
            }

        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}