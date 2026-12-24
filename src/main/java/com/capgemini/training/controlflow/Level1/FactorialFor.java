package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program calculates the factorial of a number using for loop.
class FactorialFor {
    public static void main(String[] args) {

        // Taking an integer from the user.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Checking whether the number is non-negative.
        if (number >= 0) {

            // Initializing factorial to one.
            long factorial = 1;

            // Multiplying all numbers from one to the entered number.
            for (int counter = 1; counter <= number; counter++) {
                factorial = factorial * counter;
            }

            // Printing the final factorial value.
            System.out.println("Factorial of " + number
                    + " is " + factorial);

        } else {

            // Displaying a message for negative input.
            System.out.println("Factorial is not defined for negative numbers.");
        }

        input.close();
    }
}
