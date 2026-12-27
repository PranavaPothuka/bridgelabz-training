package com.capgemini.training.methods.Level2;

import java.util.Scanner;

public class SumOfNaturalNumbersRecursion {

    // Calculate sum using recursion
    public static int calculateSumUsingRecursion(int number) {
        if (number == 1) {
            return 1;
        }

        return number + calculateSumUsingRecursion(number - 1);
    }

    // Calculate sum using formula
    public static int calculateSumUsingFormula(int number) {
        int sum = number * (number + 1) / 2;
        return sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = scanner.nextInt();

        if (number > 0) {
            int recursiveSum = calculateSumUsingRecursion(number);
            int formulaSum = calculateSumUsingFormula(number);

            System.out.println("Sum using recursion: " + recursiveSum);
            System.out.println("Sum using formula: " + formulaSum);

            if (recursiveSum == formulaSum) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Results are different.");
            }
        } else {
            System.out.println("Enter a natural number greater than zero.");
        }

        scanner.close();
    }
}