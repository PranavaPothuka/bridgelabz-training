package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class OddEvenArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get a positive number from the user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Validate the entered number
        if (number <= 0) {
            System.out.println("Invalid number. Enter a natural number.");
            input.close();
            return;
        }

        // Initialize odd and even arrays
        int size = number / 2 + 1;
        int[] odd = new int[size];
        int[] even = new int[size];

        // Initialize indexes for both arrays
        int oddIndex = 0;
        int evenIndex = 0;

        // Separate odd and even numbers
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                even[evenIndex] = i;
                evenIndex++;
            } else {
                odd[oddIndex] = i;
                oddIndex++;
            }
        }

        // Display odd numbers
        System.out.println("Odd numbers:");
        for (int i = 0; i < oddIndex; i++) {
            System.out.print(odd[i] + " ");
        }

        // Display even numbers
        System.out.println("\nEven numbers:");
        for (int i = 0; i < evenIndex; i++) {
            System.out.print(even[i] + " ");
        }

        input.close();
    }
}