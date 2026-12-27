package com.capgemini.training.methods.Level3;

import java.util.Arrays;
import java.util.Scanner;

public class NumberChecker6 {
    static int[] findFactors(int number) {
        int count = 0;
        for (int i = 1; i <= number; i++)
            if (number % i == 0) count++;
        int[] factors = new int[count];
        int index = 0;
        for (int i = 1; i <= number; i++)
            if (number % i == 0) factors[index++] = i;
        return factors;
    }
    static int findGreatest(int[] factors) {
        return factors[factors.length - 1];
    }
    static long findSum(int[] factors) {
        long sum = 0;
        for (int factor : factors) sum += factor;
        return sum;
    }
    static double findProduct(int[] factors) {
        double product = 1;
        for (int factor : factors) product *= factor;
        return product;
    }
    static double findCubeProduct(int[] factors) {
        double product = 1;
        for (int factor : factors) product *= Math.pow(factor, 3);
        return product;
    }
    static boolean isPerfect(int number) {
        return findSum(findFactors(number)) - number == number;
    }
    static boolean isAbundant(int number) {
        return findSum(findFactors(number)) - number > number;
    }
    static boolean isDeficient(int number) {
        return findSum(findFactors(number)) - number < number;
    }
    static boolean isStrong(int number) {
        int sum = 0, temp = number;
        while (temp > 0) {
            int factorial = 1;
            for (int i = 2; i <= temp % 10; i++) factorial *= i;
            sum += factorial;
            temp /= 10;
        }
        return sum == number;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();
        int[] factors = findFactors(number);
        System.out.println("Factors: " + Arrays.toString(factors));
        System.out.println("Greatest factor: " + findGreatest(factors));
        System.out.println("Sum: " + findSum(factors));
        System.out.println("Product: " + findProduct(factors));
        System.out.println("Product of cubes: " + findCubeProduct(factors));
        System.out.println("Perfect: " + isPerfect(number));
        System.out.println("Abundant: " + isAbundant(number));
        System.out.println("Deficient: " + isDeficient(number));
        System.out.println("Strong: " + isStrong(number));
    }
}