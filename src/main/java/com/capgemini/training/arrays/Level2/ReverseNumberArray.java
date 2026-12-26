package com.capgemini.training.arrays.Level2;

import java.util.Scanner;

public class ReverseNumberArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("Invalid number");
            input.close();
            return;
        }

        int temp = number;
        int count = 0;

        // Count the digits
        do {
            count++;
            temp = temp / 10;
        } while (temp > 0);

        int[] digits = new int[count];
        int[] reverse = new int[count];

        // Store digits in the array
        for (int i = 0; i < digits.length; i++) {
            digits[i] = number % 10;
            number = number / 10;
        }

        // Store digits in reverse order
        for (int i = 0; i < digits.length; i++) {
            reverse[i] = digits[digits.length - 1 - i];
        }

        // Display reversed number
        System.out.print("Reversed Number: ");

        for (int i = 0; i < reverse.length; i++) {
            System.out.print(reverse[i]);
        }

        System.out.println();
        input.close();
    }
}