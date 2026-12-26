package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program adds numbers until the user enters zero.
class SumUntilZero {
    public static void main(String[] args) {

        // Creating variables to store the total and user input.
        Scanner input = new Scanner(System.in);

        double total = 0.0;
        double enteredNumber = 0.0;

        // Asking the user to enter numbers until zero is entered.
        System.out.print("Enter a number (0 to stop): ");
        enteredNumber = input.nextDouble();

        while (enteredNumber != 0) {

            // Adding the entered number to the total.
            total = total + enteredNumber;

            // Taking the next number from the user.
            System.out.print("Enter another number (0 to stop): ");
            enteredNumber = input.nextDouble();
        }

        // Displaying the final sum after the loop ends.
        System.out.println("The total sum is: " + total);

        input.close();
    }
}
