package com.capgemini.training.controlflow.Level2;

import java.util.Scanner;

class FriendsComparison {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare friend names
        String friendOne = "Amar";
        String friendTwo = "Akbar";
        String friendThree = "Anthony";

        // Get ages of three friends
        System.out.println("Enter age of Amar:");
        int amarAge = input.nextInt();

        System.out.println("Enter age of Akbar:");
        int akbarAge = input.nextInt();

        System.out.println("Enter age of Anthony:");
        int anthonyAge = input.nextInt();

        // Get heights of three friends
        System.out.println("Enter height of Amar:");
        double amarHeight = input.nextDouble();

        System.out.println("Enter height of Akbar:");
        double akbarHeight = input.nextDouble();

        System.out.println("Enter height of Anthony:");
        double anthonyHeight = input.nextDouble();

        // Validate ages and heights
        if (amarAge < 0 || akbarAge < 0 || anthonyAge < 0 ||
                amarHeight < 0 || akbarHeight < 0 || anthonyHeight < 0) {

            System.out.println("Please enter valid ages and heights.");

        } else {

            // Find the youngest age
            int youngestAge = Math.min(amarAge,
                    Math.min(akbarAge, anthonyAge));

            // Display the youngest friend
            System.out.println("Youngest Friend(s):");

            if (amarAge == youngestAge) {
                System.out.println(friendOne);
            }

            if (akbarAge == youngestAge) {
                System.out.println(friendTwo);
            }

            if (anthonyAge == youngestAge) {
                System.out.println(friendThree);
            }

            // Find the maximum height
            double tallestHeight = Math.max(amarHeight,
                    Math.max(akbarHeight, anthonyHeight));

            // Display the tallest friend
            System.out.println("Tallest Friend(s):");

            if (amarHeight == tallestHeight) {
                System.out.println(friendOne);
            }

            if (akbarHeight == tallestHeight) {
                System.out.println(friendTwo);
            }

            if (anthonyHeight == tallestHeight) {
                System.out.println(friendThree);
            }
        }

        // Close Scanner
        input.close();
    }
}
