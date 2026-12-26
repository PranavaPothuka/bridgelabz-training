package com.capgemini.training.arrays.Level2;

import java.util.Scanner;

public class LargestSecondLargestDigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("Invalid number");
            input.close();
            return;
        }

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Store digits in an array
        while (number > 0 && index < maxDigit) {
            digits[index] = number % 10;
            number = number / 10;
            index++;
        }

        if (index == 0) {
            digits[index] = 0;
            index++;
        }

        int largest = -1;
        int secondLargest = -1;

        // Find largest and second largest distinct digits
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest &&
                    digits[i] < largest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest Digit: " + largest);

        if (secondLargest == -1) {
            System.out.println("Second largest digit does not exist");
        } else {
            System.out.println("Second Largest Digit: " + secondLargest);
        }

        input.close();
    }
}