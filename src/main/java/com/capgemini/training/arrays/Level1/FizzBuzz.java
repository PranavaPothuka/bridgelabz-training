package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class FizzBuzz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get a positive number from the user
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Validate the entered number
        if (number <= 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }

        // Initialize a String array to store FizzBuzz results
        String[] results = new String[number + 1];

        // Generate FizzBuzz results from 0 to number
        for (int i = 0; i < results.length; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                results[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                results[i] = "Fizz";
            } else if (i % 5 == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(i);
            }
        }

        // Display the results with their positions
        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + (i + 1)
                    + " = " + results[i]);
        }

        input.close();
    }
}