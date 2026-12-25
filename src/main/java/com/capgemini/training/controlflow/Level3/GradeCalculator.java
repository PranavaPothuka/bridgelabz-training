package com.capgemini.training.controlflow.Level3;

import java.util.Scanner;

class GradeCalculator {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get marks of three subjects
        System.out.println("Enter Physics marks:");
        double physics = input.nextDouble();

        System.out.println("Enter Chemistry marks:");
        double chemistry = input.nextDouble();

        System.out.println("Enter Maths marks:");
        double maths = input.nextDouble();

        // Calculate average marks
        double totalMarks = physics + chemistry + maths;
        double averageMarks = totalMarks / 3;

        // Initialize grade and remarks
        String grade;
        String remarks;

        // Check whether marks are valid
        if (physics < 0 || physics > 100 ||
                chemistry < 0 || chemistry > 100 ||
                maths < 0 || maths > 100) {

            System.out.println("Please enter marks between 0 and 100.");

        } else {

            // Calculate grade based on average marks
            if (averageMarks >= 80) {
                grade = "A";
                remarks = "Level 4, above agency-normalized standards";

            } else if (averageMarks >= 70) {
                grade = "B";
                remarks = "Level 3, at agency-normalized standards";

            } else if (averageMarks >= 60) {
                grade = "C";
                remarks = "Level 2, approaching agency-normalized standards";

            } else if (averageMarks >= 50) {
                grade = "D";
                remarks = "Level 1, well below agency-normalized standards";

            } else if (averageMarks >= 40) {
                grade = "E";
                remarks = "Level 1-, too below agency-normalized standards";

            } else {
                grade = "R";
                remarks = "Remedial standards";
            }

            // Display average, grade and remarks
            System.out.println("Average Marks: " + averageMarks);
            System.out.println("Grade: " + grade);
            System.out.println("Remarks: " + remarks);
        }

        // Close Scanner
        input.close();
    }
}