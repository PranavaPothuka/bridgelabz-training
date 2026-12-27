package com.capgemini.training.methods.Level3;

import java.util.Scanner;

public class NumberChecker5 {
    static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int i = 2; i <= number / i; i++)
            if (number % i == 0) return false;
        return true;
    }
    static boolean isNeon(int number) {
        long square = (long) number * number;
        long sum = 0;
        while (square > 0) { sum += square % 10; square /= 10; }
        return sum == number;
    }
    static boolean isSpy(int number) {
        long sum = 0, product = 1;
        while (number > 0) {
            sum += number % 10;
            product *= number % 10;
            number /= 10;
        }
        return sum == product;
    }
    static boolean isAutomorphic(int number) {
        long square = (long) number * number;
        return String.valueOf(square).endsWith(String.valueOf(number));
    }
    static boolean isBuzz(int number) {
        return number % 7 == 0 || number % 10 == 7;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();
        System.out.println("Prime: " + isPrime(number));
        System.out.println("Neon: " + isNeon(number));
        System.out.println("Spy: " + isSpy(number));
        System.out.println("Automorphic: " + isAutomorphic(number));
        System.out.println("Buzz: " + isBuzz(number));
    }
}