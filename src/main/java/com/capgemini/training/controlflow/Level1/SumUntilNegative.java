package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program adds numbers until zero or a negative number is entered.
class SumUntilNegative {
    public static void main(String[] args) {

        // Creating variables to store the sum and user input.
        Scanner input = new Scanner(System.in);

        double total = 0.0;
        double enteredNumber;

        // Running the loop until a break statement stops it.
        while (true) {

            System.out.print("Enter a number (0 or negative to stop): ");
            enteredNumber = input.nextDouble();

            // Stopping the loop if the entered number is zero or negative.
            if (enteredNumber <= 0) {
                break;
            }

            // Adding only positive numbers to the total.
            total = total + enteredNumber;
        }

        // Printing the sum of all positive numbers entered.
        System.out.println("The total sum is: " + total);

        input.close();
    }
}

