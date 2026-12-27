package com.capgemini.training.methods.Level2;

import java.util.Scanner;

public class NumberAnalysis {

    // Check whether a number is positive
    public static boolean isPositive(int number) {
        return number > 0;
    }

    // Check whether a number is even
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    // Compare two numbers
    public static int compare(int number1, int number2) {
        if (number1 > number2) {
            return 1;
        } else if (number1 == number2) {
            return 0;
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberCount = 5;
        int[] numbers = new int[numberCount];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();

            if (isPositive(numbers[i])) {
                System.out.print(numbers[i] + " is positive.");

                if (isEven(numbers[i])) {
                    System.out.println(" It is even.");
                } else {
                    System.out.println(" It is odd.");
                }

            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is negative.");
            } else {
                System.out.println("Number is zero.");
            }
        }

        int result = compare(numbers[0], numbers[numbers.length - 1]);

        if (result == 1) {
            System.out.println("First number is greater than last number.");
        } else if (result == 0) {
            System.out.println("First and last numbers are equal.");
        } else {
            System.out.println("First number is less than last number.");
        }

        scanner.close();
    }
}