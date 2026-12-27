package com.capgemini.training.methods.Level2;

import java.util.Scanner;

public class FactorsOfNumber {

    // Find and store all factors in an array
    public static int[] findFactors(int number) {
        int count = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index] = i;
                index++;
            }
        }

        return factors;
    }

    // Calculate sum of factors
    public static int calculateSum(int[] factors) {
        int sum = 0;

        for (int i = 0; i < factors.length; i++) {
            sum += factors[i];
        }

        return sum;
    }

    // Calculate product of factors
    public static long calculateProduct(int[] factors) {
        long product = 1;

        for (int i = 0; i < factors.length; i++) {
            product *= factors[i];
        }

        return product;
    }

    // Calculate sum of squares of factors
    public static double calculateSumOfSquares(int[] factors) {
        double sum = 0;

        for (int i = 0; i < factors.length; i++) {
            sum += Math.pow(factors[i], 2);
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        if (number > 0) {
            int[] factors = findFactors(number);

            System.out.print("Factors: ");
            for (int i = 0; i < factors.length; i++) {
                System.out.print(factors[i] + " ");
            }

            int sum = calculateSum(factors);
            long product = calculateProduct(factors);
            double sumOfSquares = calculateSumOfSquares(factors);

            System.out.println("\nSum of factors: " + sum);
            System.out.println("Product of factors: " + product);
            System.out.println("Sum of squares: " + sumOfSquares);
        } else {
            System.out.println("Enter a positive number.");
        }

        scanner.close();
    }
}