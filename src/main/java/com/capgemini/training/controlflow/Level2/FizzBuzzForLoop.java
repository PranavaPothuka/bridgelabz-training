package com.capgemini.training.controlflow.Level2;

import java.util.Scanner;

class FizzBuzzForLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get input from user
        System.out.println("Enter a positive integer:");
        int number = input.nextInt();

        // Check whether the input is positive
        if (number > 0) {

            // Iterate from 1 to the given number
            for (int i = 1; i <= number; i++) {

                // Check multiples of both 3 and 5 first
                if (i % 3 == 0 && i % 5 == 0) {
                    System.out.println("FizzBuzz");

                } else if (i % 3 == 0) {

                    // Print Fizz for multiples of 3
                    System.out.println("Fizz");

                } else if (i % 5 == 0) {

                    // Print Buzz for multiples of 5
                    System.out.println("Buzz");

                } else {

                    // Print the number if no condition matches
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