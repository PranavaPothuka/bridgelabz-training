package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class FactorsOfNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get a positive number from the user
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Validate the entered number
        if (number <= 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }

        // Initialize factors array and index
        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        // Find factors of the given number
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {

                // Increase array size when it becomes full
                if (index == maxFactor) {
                    maxFactor = maxFactor * 2;

                    // Create a temporary array
                    int[] temp = new int[maxFactor];

                    // Copy existing factors into temporary array
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }

                    // Assign the new array
                    factors = temp;
                }

                // Store the factor in the array
                factors[index] = i;
                index++;
            }
        }

        // Display all factors
        System.out.println("Factors of " + number + " are:");
        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }

        input.close();
    }
}