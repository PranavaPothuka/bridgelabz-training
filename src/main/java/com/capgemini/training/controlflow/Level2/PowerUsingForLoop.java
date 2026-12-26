package com.capgemini.training.controlflow.Level2;

import java.util.Scanner;

class PowerUsingForLoop {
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

        // Check whether power is non-negative
        if (power >= 0) {

            // Multiply number repeatedly using for loop
            for (int i = 1; i <= power; i++) {

                // Calculate power
                result = result * number;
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