package com.capgemini.training.methods.Level2;

import java.util.Scanner;

public class StudentVoteChecker {

    // Check whether the student can vote
    public boolean canStudentVote(int age) {
        if (age < 0) {
            return false;
        } else if (age >= 18) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StudentVoteChecker checker = new StudentVoteChecker();

        int numberOfStudents = 10;
        int[] ages = new int[numberOfStudents];

        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = scanner.nextInt();

            boolean result = checker.canStudentVote(ages[i]);

            if (result) {
                System.out.println("Student can vote.");
            } else {
                System.out.println("Student cannot vote.");
            }
        }

        scanner.close();
    }
}