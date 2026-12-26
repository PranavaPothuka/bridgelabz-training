package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program calculates the factorial of a number using while loop.
class FactorialWhile {
    public static void main(String[] args) {

        // Taking an integer from the user.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Checking whether the entered number is non-negative.
        if (number >= 0) {

            // Initializing factorial to one.
            long factorial = 1;
            int counter = 1;

            // Multiplying numbers from one to the entered number.
            while (counter <= number) {
                factorial = factorial * counter;
                counter++;
            }

            // Displaying the calculated factorial.
            System.out.println("Factorial of " + number
                    + " is " + factorial);

        } else {

            // Factorial is not defined for negative integers.
            System.out.println("Factorial is not defined for negative numbers.");
        }

        input.close();
    }
}
