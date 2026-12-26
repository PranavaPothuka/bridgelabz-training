package com.capgemini.training.arrays.Level2;

import java.util.Scanner;

public class StudentGradesMatrix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number of students");
            input.close();
            return;
        }

        int[][] marks = new int[number][3];
        double[] percentage = new double[number];
        String[] grade = new String[number];

        // Take marks of each student
        for (int i = 0; i < number; i++) {
            System.out.println("Student " + (i + 1));

            for (int j = 0; j < 3; j++) {
                System.out.print("Enter marks for subject " + (j + 1) + ": ");
                marks[i][j] = input.nextInt();

                if (marks[i][j] < 0 || marks[i][j] > 100) {
                    System.out.println("Enter marks between 0 and 100");
                    j--;
                }
            }
        }

        // Calculate percentage and grade
        for (int i = 0; i < number; i++) {
            int total = 0;

            for (int j = 0; j < 3; j++) {
                total = total + marks[i][j];
            }

            percentage[i] = total / 3.0;

            if (percentage[i] >= 90) {
                grade[i] = "A";
            } else if (percentage[i] >= 80) {
                grade[i] = "B";
            } else if (percentage[i] >= 70) {
                grade[i] = "C";
            } else if (percentage[i] >= 60) {
                grade[i] = "D";
            } else {
                grade[i] = "F";
            }
        }

        // Display marks and grades
        for (int i = 0; i < number; i++) {
            System.out.println("\nStudent " + (i + 1));

            for (int j = 0; j < 3; j++) {
                System.out.println("Subject " + (j + 1) + ": " + marks[i][j]);
            }

            System.out.println("Percentage: " + percentage[i]);
            System.out.println("Grade: " + grade[i]);
        }

        input.close();
    }
}