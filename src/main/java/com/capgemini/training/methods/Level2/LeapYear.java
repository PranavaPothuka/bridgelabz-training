package com.capgemini.training.methods.Level2;

import java.util.Scanner;

public class LeapYear {

    // Check whether the year is a leap year
    public static boolean isLeapYear(int year) {

        boolean leapYear = (year % 400 == 0) ||
                (year % 4 == 0 && year % 100 != 0);

        return leapYear;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = scanner.nextInt();

        int minimumYear = 1582;

        if (year >= minimumYear) {
            boolean result = isLeapYear(year);

            if (result) {
                System.out.println("Year is a Leap Year.");
            } else {
                System.out.println("Year is not a Leap Year.");
            }
        } else {
            System.out.println("Enter a year greater than or equal to 1582.");
        }

        scanner.close();
    }
}