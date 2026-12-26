package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get a number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize an array to store results from 6 to 9
        int[] multiplicationResult = new int[4];

        // Calculate multiplication results
        for (int i = 0; i < multiplicationResult.length; i++) {
            multiplicationResult[i] = number * (i + 6);
        }

        // Display multiplication results
        for (int i = 0; i < multiplicationResult.length; i++) {
            System.out.println(number + " * " + (i + 6)
                    + " = " + multiplicationResult[i]);
        }

        input.close();
    }
}