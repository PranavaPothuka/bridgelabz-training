package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program calculates the sum using both a while loop and formula.
class NaturalNumberSumWhile {
    public static void main(String[] args) {

        // Taking a number from the user.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Checking whether the entered number is a natural number.
        if (number > 0) {

            // Calculating the sum using the mathematical formula.
            int formulaSum = number * (number + 1) / 2;

            // Initializing variables for the while loop calculation.
            int loopSum = 0;
            int counter = 1;

            // Adding natural numbers one by one using while loop.
            while (counter <= number) {
                loopSum = loopSum + counter;
                counter++;
            }

            // Comparing the results obtained from both methods.
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + loopSum);

            if (formulaSum == loopSum) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Both results are not matching.");
            }

        } else {

            // Displaying a message if the number is not natural.
            System.out.println("The number is not a natural number.");
        }

        input.close();
    }
}

