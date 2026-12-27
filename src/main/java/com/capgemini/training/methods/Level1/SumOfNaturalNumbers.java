package com.capgemini.training.methods.Level1;

import java.util.Scanner;

public class SumOfNaturalNumbers {

    // Calculate the sum of natural numbers using a loop
    public int calculateSum(int number) {
        int sum = 0;

        for (int i = 1; i <= number; i++) {
            sum = sum + i;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        SumOfNaturalNumbers naturalNumbers = new SumOfNaturalNumbers();

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int result = naturalNumbers.calculateSum(number);

        System.out.println("Sum of natural numbers: " + result);

        scanner.close();
    }
}