package com.capgemini.training.controlflow.Level3;

import java.util.Scanner;

class LeapYearLogical {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get year from user
        System.out.println("Enter a year:");
        int year = input.nextInt();

        // Declare fixed starting year
        int startingYear = 1582;

        // Check leap year using logical operators
        if (year >= startingYear &&
                (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {

            System.out.println(year + " is a Leap Year");

        } else if (year >= startingYear) {

            System.out.println(year + " is not a Leap Year");

        } else {
            System.out.println("Year must be 1582 or greater.");
        }

        // Close Scanner
        input.close();
    }
}