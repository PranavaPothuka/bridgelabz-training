package com.capgemini.training.controlflow.Level3;

import java.util.Scanner;

class AbundantNumber {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.println("Enter a positive integer:");
        int number = input.nextInt();

        // Initialize sum of factors
        int sum = 0;

        // Check whether number is positive
        if (number > 0) {

            // Find factors using for loop
            for (int i = 1; i < number; i++) {

                // Check whether i is a factor
                if (number % i == 0) {

                    // Add factor to sum
                    sum = sum + i;
                }
            }

            // Check whether sum is greater than number
            if (sum > number) {
                System.out.println(number + " is an Abundant Number");
            } else {
                System.out.println(number + " is not an Abundant Number");
            }

            // Display sum of factors
            System.out.println("Sum of factors: " + sum);

        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}