package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class TwoDToOneDArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get number of rows and columns
        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();

        System.out.print("Enter number of columns: ");
        int columns = input.nextInt();

        // Validate array dimensions
        if (rows <= 0 || columns <= 0) {
            System.out.println("Invalid rows or columns.");
            input.close();
            return;
        }

        // Initialize a 2D array
        int[][] matrix = new int[rows][columns];

        // Get matrix elements from the user
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = input.nextInt();
            }
        }

        // Initialize a 1D array to store matrix elements
        int[] array = new int[rows * columns];

        // Initialize index for the 1D array
        int index = 0;

        // Copy 2D array elements into 1D array
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                array[index] = matrix[i][j];
                index++;
            }
        }

        // Display the 1D array
        System.out.println("Elements of 1D array:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        input.close();
    }
}