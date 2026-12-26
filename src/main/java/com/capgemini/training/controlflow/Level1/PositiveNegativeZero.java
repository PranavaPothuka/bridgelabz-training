package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program identifies whether a number is positive, negative or zero.
class PositiveNegativeZero {
    public static void main(String[] args) {

        // Getting a number from the user.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Checking the number using if-else conditions.
        if (number > 0) {

            System.out.println("The number is positive.");

        } else if (number < 0) {

            System.out.println("The number is negative.");

        } else {

            System.out.println("The number is zero.");
        }

        input.close();
    }
}
