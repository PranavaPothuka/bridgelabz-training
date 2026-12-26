package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class NumberClassification {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Initialize an array to store 5 numbers
        int[] numbers = new int[5];

        // Get 5 numbers from the user
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Check whether numbers are positive, negative or zero
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                System.out.print(numbers[i] + " is positive");

                // Check whether positive number is even or odd
                if (numbers[i] % 2 == 0) {
                    System.out.println(" and even.");
                } else {
                    System.out.println(" and odd.");
                }
            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is negative.");
            } else {
                System.out.println("Number is zero.");
            }
        }

        // Compare the first and last array elements
        if (numbers[0] == numbers[numbers.length - 1]) {
            System.out.println("First and last elements are equal.");
        } else if (numbers[0] > numbers[numbers.length - 1]) {
            System.out.println("First element is greater.");
        } else {
            System.out.println("Last element is greater.");
        }

        input.close();
    }
}