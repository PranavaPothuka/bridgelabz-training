package com.capgemini.training.controlflow.Level2;

import java.util.Scanner;

class MultiplesUsingWhileLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.println("Enter a positive integer less than 100:");
        int number = input.nextInt();

        // Check whether number is positive and less than 100
        if (number > 0 && number < 100) {

            // Initialize counter from 99
            int counter = 99;

            // Iterate backwards using while loop
            while (counter >= 1) {

                // Check whether counter is a multiple of number
                if (counter % number == 0) {
                    System.out.println(counter);
                }

                // Decrement counter
                counter--;
            }

        } else {
            System.out.println("Please enter a positive integer less than 100.");
        }

        // Close Scanner
        input.close();
    }
}