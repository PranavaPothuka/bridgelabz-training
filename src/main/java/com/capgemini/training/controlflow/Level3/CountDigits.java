package com.capgemini.training.controlflow.Level3;

import java.util.Scanner;

class CountDigits {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.println("Enter an integer:");
        int number = input.nextInt();

        // Store original number
        int originalNumber = number;

        // Initialize digit count
        int count = 0;

        // Convert negative number to positive
        if (number < 0) {
            number = -number;
        }

        // Count digits using while loop
        if (number == 0) {
            count = 1;
        } else {

            while (number != 0) {

                // Remove last digit
                number = number / 10;

                // Increase digit count
                count++;
            }
        }

        // Display digit count
        System.out.println("Number of digits in " + originalNumber + " = " + count);

        // Close Scanner
        input.close();
    }
}