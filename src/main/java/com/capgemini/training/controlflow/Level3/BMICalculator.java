package com.capgemini.training.controlflow.Level3;

import java.util.Scanner;

class BMICalculator {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get weight and height from user
        System.out.println("Enter weight in kg:");
        double weight = input.nextDouble();

        System.out.println("Enter height in cm:");
        double height = input.nextDouble();

        // Convert height from cm to meters
        double heightInMeters = height / 100;

        // Calculate BMI
        double bmi = 0;

        // Check valid weight and height
        if (weight > 0 && height > 0) {

            bmi = weight / (heightInMeters * heightInMeters);

            // Determine weight status
            if (bmi <= 18.4) {
                System.out.println("Status: Underweight");

            } else if (bmi <= 24.9) {
                System.out.println("Status: Normal");

            } else if (bmi <= 39.9) {
                System.out.println("Status: Overweight");

            } else {
                System.out.println("Status: Obese");
            }

            // Display BMI
            System.out.println("Your BMI is: " + bmi);

        } else {
            System.out.println("Please enter valid weight and height.");
        }

        // Close Scanner
        input.close();
    }
}