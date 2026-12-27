package com.capgemini.training.methods.Level3;

import java.util.Scanner;

public class NumberChecker3 {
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
    static int sumDigits(int[] digits) {
        int sum = 0;
        for (int digit : digits) sum += digit;
        return sum;
    }
    static int sumSquares(int[] digits) {
        int sum = 0;
        for (int digit : digits) sum += (int) Math.pow(digit, 2);
        return sum;
    }
    static boolean isHarshad(int number, int[] digits) {
        return number % sumDigits(digits) == 0;
    }
    static int[][] findFrequency(int[] digits) {
        int[][] frequency = new int[10][2];
        for (int i = 0; i < 10; i++) frequency[i][0] = i;
        for (int digit : digits) frequency[digit][1]++;
        return frequency;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();
        int[] digits = getDigits(number);
        System.out.println("Digit count: " + countDigits(number));
        System.out.println("Sum of digits: " + sumDigits(digits));
        System.out.println("Sum of squares: " + sumSquares(digits));
        System.out.println("Harshad: " + isHarshad(number, digits));
        System.out.println("Digit\tFrequency");
        for (int[] row : findFrequency(digits))
            if (row[1] > 0) System.out.println(row[0] + "\t" + row[1]);
    }
}