package com.capgemini.training.strings.Level2;

import java.util.Scanner;

public class StudentScorecard {

    public static int[][] generateMarks(int students) {
        int[][] marks = new int[students][3];

        for (int i = 0; i < students; i++) {
            for (int j = 0; j < 3; j++) {
                marks[i][j] = (int) (Math.random() * 100);
            }
        }

        return marks;
    }

    public static String calculateGrade(double percentage) {
        if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 50) {
            return "D";
        } else if (percentage >= 40) {
            return "E";
        } else {
            return "R";
        }
    }

    public static void displayScorecard(int[][] marks) {
        System.out.println("Student\tPhysics\tChemistry\tMaths"
                + "\tTotal\tAverage\tPercentage\tGrade");

        for (int i = 0; i < marks.length; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];

            double average = Math.round(total / 3.0 * 100.0) / 100.0;
            double percentage = Math.round(total / 3.0 * 100.0) / 100.0;

            String grade = calculateGrade(percentage);

            System.out.println((i + 1) + "\t"
                    + marks[i][0] + "\t"
                    + marks[i][1] + "\t\t"
                    + marks[i][2] + "\t"
                    + total + "\t"
                    + average + "\t"
                    + percentage + "%\t\t"
                    + grade);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        int[][] marks = generateMarks(students);

        displayScorecard(marks);
    }
}