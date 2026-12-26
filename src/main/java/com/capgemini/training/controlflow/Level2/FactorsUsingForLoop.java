package com.capgemini.training.controlflow.Level2;

import java.util.Scanner;

class FactorsUsingForLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.println("Enter a positive integer:");
        int number = input.nextInt();

        // Check whether the number is positive
        if (number > 0) {

            // Iterate from 1 to the given number
            for (int i = 1; i <= number; i++) {

                // Check whether i is a factor of the number
                if (number % i == 0) {
                    System.out.println(i);
                }
            }

        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}