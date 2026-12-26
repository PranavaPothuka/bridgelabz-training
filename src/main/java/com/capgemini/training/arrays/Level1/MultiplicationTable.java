package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get a number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize an array to store multiplication results
        int[] multiplicationResult = new int[10];

        // Calculate multiplication results from 1 to 10
        for (int i = 0; i < multiplicationResult.length; i++) {
            multiplicationResult[i] = number * (i + 1);
        }

        // Display the multiplication table
        for (int i = 0; i < multiplicationResult.length; i++) {
            System.out.println(number + " * " + (i + 1)
                    + " = " + multiplicationResult[i]);
        }

        input.close();
    }
}