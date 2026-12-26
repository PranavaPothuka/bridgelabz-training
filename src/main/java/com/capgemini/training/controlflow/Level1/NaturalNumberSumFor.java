package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program calculates the sum using both a for loop and formula.
class NaturalNumberSumFor {
    public static void main(String[] args) {

        // Taking a number from the user.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Checking whether the entered number is a natural number.
        if (number > 0) {

            // Finding the sum using the mathematical formula.
            int formulaSum = number * (number + 1) / 2;

            // Initializing the variable to store the for loop sum.
            int loopSum = 0;

            // Adding numbers from one to the entered number.
            for (int counter = 1; counter <= number; counter++) {
                loopSum = loopSum + counter;
            }

            // Comparing the sum calculated by both methods.
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + loopSum);

            if (formulaSum == loopSum) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Both results are not matching.");
            }

        } else {

            // Displaying a message for an invalid natural number.
            System.out.println("The number is not a natural number.");
        }

        input.close();
    }
}
