package com.capgemini.training.controlflow.Level1;

import java.util.Scanner;

// Class to check whether a date belongs to spring season
class SpringSeason {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get month and day from user
        System.out.print("Enter month: ");
        int month = input.nextInt();

        System.out.print("Enter day: ");
        int day = input.nextInt();

        // Check whether the date is within spring season
        if ((month == 3 && day >= 20 && day <= 31)
                || (month == 4 && day >= 1 && day <= 30)
                || (month == 5 && day >= 1 && day <= 31)
                || (month == 6 && day >= 1 && day <= 20)) {

            System.out.println("Its a Spring Season");

        } else {

            System.out.println("Not a Spring Season");
        }

        // Close Scanner
        input.close();
    }
}