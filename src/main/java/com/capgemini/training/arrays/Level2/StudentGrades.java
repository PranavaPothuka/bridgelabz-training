package com.capgemini.training.arrays.Level2;

import java.util.Scanner;

public class StudentGrades {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number of students");
            input.close();
            return;
        }

        int[] physics = new int[number];
        int[] chemistry = new int[number];
        int[] maths = new int[number];

        double[] percentage = new double[number];
        String[] grade = new String[number];

        // Take marks of students
        for (int i = 0; i < number; i++) {
            System.out.println("Student " + (i + 1));

            System.out.print("Enter Physics marks: ");
            physics[i] = input.nextInt();

            System.out.print("Enter Chemistry marks: ");
            chemistry[i] = input.nextInt();

            System.out.print("Enter Maths marks: ");
            maths[i] = input.nextInt();

            if (physics[i] < 0 || physics[i] > 100 ||
                    chemistry[i] < 0 || chemistry[i] > 100 ||
                    maths[i] < 0 || maths[i] > 100) {
                System.out.println("Enter marks between 0 and 100");
                i--;
            }
        }

        // Calculate percentage and grade
        for (int i = 0; i < number; i++) {
            int total = physics[i] + chemistry[i] + maths[i];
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

        // Display student details
        for (int i = 0; i < number; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.println("Physics: " + physics[i]);
            System.out.println("Chemistry: " + chemistry[i]);
            System.out.println("Maths: " + maths[i]);
            System.out.println("Percentage: " + percentage[i]);
            System.out.println("Grade: " + grade[i]);
        }

        input.close();
    }
}