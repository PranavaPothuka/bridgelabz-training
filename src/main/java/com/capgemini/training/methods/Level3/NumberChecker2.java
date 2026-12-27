package com.capgemini.training.methods.Level3;

import java.util.Scanner;

public class NumberChecker2 {
    static int countDigits(int number) {
        return String.valueOf(number).length();
    }
    static int[] getDigits(int number) {
        int[] digits = new int[countDigits(number)];
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }
        return digits;
    }
    static boolean isDuck(int[] digits) {
        for (int i = 1; i < digits.length; i++)
            if (digits[i] == 0) return true;
        return false;
    }
    static boolean isArmstrong(int number, int[] digits) {
        int sum = 0;
        for (int digit : digits) sum += (int) Math.pow(digit, digits.length);
        return sum == number;
    }
    static int[] findLargestTwo(int[] digits) {
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int digit : digits) {
            if (digit > first) { second = first; first = digit; }
            else if (digit > second && digit != first) second = digit;
        }
        return new int[] {first, second};
    }
    static int[] findSmallestTwo(int[] digits) {
        int first = Integer.MAX_VALUE, second = Integer.MAX_VALUE;
        for (int digit : digits) {
            if (digit < first) { second = first; first = digit; }
            else if (digit < second && digit != first) second = digit;
        }
        return new int[] {first, second};
    }
    static void printPair(String label, int[] pair, int missing) {
        System.out.println(label + ": " + pair[0] + ", second: "
                + (pair[1] == missing ? "none" : pair[1]));
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();
        int[] digits = getDigits(number);
        System.out.println("Digit count: " + countDigits(number));
        System.out.println("Duck: " + isDuck(digits));
        System.out.println("Armstrong: " + isArmstrong(number, digits));
        printPair("Largest", findLargestTwo(digits), Integer.MIN_VALUE);
        printPair("Smallest", findSmallestTwo(digits), Integer.MAX_VALUE);
    }
}