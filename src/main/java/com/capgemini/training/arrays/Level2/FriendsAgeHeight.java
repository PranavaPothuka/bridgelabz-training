package com.capgemini.training.arrays.Level2;

import java.util.Scanner;

public class FriendsAgeHeight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] age = new int[3];
        double[] height = new double[3];

        // Take age and height of friends
        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter age of " + names[i] + ": ");
            age[i] = input.nextInt();

            System.out.print("Enter height of " + names[i] + ": ");
            height[i] = input.nextDouble();
        }

        int youngest = 0;
        int tallest = 0;

        // Find youngest and tallest friend
        for (int i = 1; i < names.length; i++) {
            if (age[i] < age[youngest]) {
                youngest = i;
            }

            if (height[i] > height[tallest]) {
                tallest = i;
            }
        }

        System.out.println("Youngest Friend: " + names[youngest]);
        System.out.println("Tallest Friend: " + names[tallest]);

        input.close();
    }
}