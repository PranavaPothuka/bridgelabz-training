package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class StudentVotingEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Initialize an array to store ages of 10 students
        int[] ages = new int[10];

        // Get ages from the user
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
        }

        // Check voting eligibility of each student
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] < 0) {
                System.out.println("Invalid age: " + ages[i]);
            } else if (ages[i] >= 18) {
                System.out.println("Student with age " + ages[i] + " can vote.");
            } else {
                System.out.println("Student with age " + ages[i] + " cannot vote.");
            }
        }

        input.close();
    }
}