package com.capgemini.training.methods.Level3;

import java.util.Arrays;
import java.util.Scanner;

public class NumberChecker4 {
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
    static int[] reverse(int[] digits) {
        int[] reversed = new int[digits.length];
        for (int i = 0; i < digits.length; i++) reversed[i] = digits[digits.length - 1 - i];
        return reversed;
    }
    static boolean areEqual(int[] first, int[] second) {
        if (first.length != second.length) return false;
        for (int i = 0; i < first.length; i++)
            if (first[i] != second[i]) return false;
        return true;
    }
    static boolean isPalindrome(int[] digits) {
        return areEqual(digits, reverse(digits));
    }
    static boolean isDuck(int[] digits) {
        for (int i = 1; i < digits.length; i++)
            if (digits[i] == 0) return true;
        return false;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();
        int[] digits = getDigits(number);
        System.out.println("Digit count: " + countDigits(number));
        System.out.println("Reversed: " + Arrays.toString(reverse(digits)));
        System.out.println("Palindrome: " + isPalindrome(digits));
        System.out.println("Duck: " + isDuck(digits));
    }
}