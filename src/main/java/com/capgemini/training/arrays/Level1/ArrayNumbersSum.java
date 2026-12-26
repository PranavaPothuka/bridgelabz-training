package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class ArrayNumbersSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Initialize an array with maximum size 10
        double[] numbers = new double[10];

        // Initialize variables to store total and array index
        double total = 0.0;
        int index = 0;

        // Take numbers until 0, negative number or maximum size
        while (true) {
            if (index == numbers.length) {
                break;
            }

            System.out.print("Enter a positive number (0 to stop): ");
            double number = input.nextDouble();

            // Stop if the entered number is zero or negative
            if (number <= 0) {
                break;
            }

            // Store the number in the array
            numbers[index] = number;
            index++;
        }

        // Calculate the sum of entered numbers
        for (int i = 0; i < index; i++) {
            total = total + numbers[i];
        }

        // Display the entered numbers
        System.out.println("Entered numbers are:");
        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
        }

        // Display the total sum
        System.out.println("Total sum: " + total);

        input.close();
    }
}