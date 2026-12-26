package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class MeanHeight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Initialize an array to store heights of 11 players
        double[] heights = new double[11];

        // Initialize variable to calculate total height
        double sum = 0.0;

        // Get heights from the user
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            heights[i] = input.nextDouble();

            // Add each height to the sum
            sum = sum + heights[i];
        }

        // Calculate mean height
        double mean = sum / heights.length;

        // Display mean height
        System.out.println("Mean height of football players: " + mean);

        input.close();
    }
}