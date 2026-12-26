package com.capgemini.training.controlflow.Level2;

import java.util.Scanner;

class MultiplesUsingForLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.println("Enter a positive integer less than 100:");
        int number = input.nextInt();

        // Check whether number is positive and less than 100
        if (number > 0 && number < 100) {

            // Iterate backwards from 99 to 1
            for (int i = 99; i >= 1; i--) {

                // Check whether i is a multiple of the given number
                if (i % number == 0) {
                    System.out.println(i);
                }
            }

        } else {
            System.out.println("Please enter a positive integer less than 100.");
        }

        // Close Scanner
        input.close();
    }
}