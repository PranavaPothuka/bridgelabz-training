package com.capgemini.training.controlflow.Level2;

import java.util.Scanner;

class PowerUsingWhileLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get base number from user
        System.out.println("Enter the base number:");
        int number = input.nextInt();

        // Get power from user
        System.out.println("Enter the power:");
        int power = input.nextInt();

        // Initialize result to 1
        int result = 1;

        // Initialize counter to zero
        int counter = 0;

        // Check whether power is non-negative
        if (power >= 0) {

            // Repeat multiplication until counter reaches power
            while (counter < power) {

                // Multiply result by the base number
                result = result * number;

                // Increment counter
                counter++;
            }

            // Display the result
            System.out.println(number + " raised to power " +
                    power + " = " + result);

        } else {
            System.out.println("Power must be a non-negative integer.");
        }

        // Close Scanner
        input.close();
    }
}