package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program checks a natural number and calculates its sum.
class SumOfNaturalNumbers {
    public static void main(String[] args) {

        // Taking a number from the user.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Checking whether the entered number is a natural number.
        boolean isNaturalNumber = number > 0;

        if (isNaturalNumber) {

            // Calculating the sum using the mathematical formula.
            int sum = number * (number + 1) / 2;

            // Displaying the calculated sum.
            System.out.println("The sum of " + number
                    + " natural numbers is " + sum);

        } else {

            // Displaying a message for an invalid natural number.
            System.out.println("The number " + number
                    + " is not a natural number.");
        }

        input.close();
    }
}
