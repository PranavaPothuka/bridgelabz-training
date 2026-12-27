package com.capgemini.training.methods.Level1;

import java.util.Scanner;

public class PositiveNegativeZero {

    // Check whether the number is positive, negative or zero
    public int checkNumber(int number) {
        if (number < 0) {
            return -1;
        } else if (number > 0) {
            return 1;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        PositiveNegativeZero check = new PositiveNegativeZero();

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int result = check.checkNumber(number);

        if (result == 1) {
            System.out.println("Positive Number");
        } else if (result == -1) {
            System.out.println("Negative Number");
        } else {
            System.out.println("Zero");
        }

        scanner.close();
    }
}