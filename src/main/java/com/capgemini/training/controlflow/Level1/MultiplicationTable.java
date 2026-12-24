package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program prints a multiplication table from 6 to 9.
class MultiplicationTable {
    public static void main(String[] args) {

        // Taking a number from the user.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Printing the multiplication table from 6 to 9.
        for (int counter = 6; counter <= 9; counter++) {

            // Calculating the multiplication result.
            int result = number * counter;

            // Displaying the multiplication in the required format.
            System.out.println(number + " * " + counter + " = " + result);
        }

        input.close();
    }
}
