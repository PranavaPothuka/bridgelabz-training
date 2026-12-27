package com.capgemini.training.methods.Level2;

import java.util.Scanner;

public class BMICalculator {

    // Calculate BMI for all 10 persons and store it in the array
    public static void calculateBMI(double[][] persons) {

        for (int i = 0; i < persons.length; i++) {

            double weight = persons[i][0];
            double heightInCm = persons[i][1];

            // Convert height from cm to meters
            double heightInMeters = heightInCm / 100;

            // Calculate BMI
            double bmi = weight / (heightInMeters * heightInMeters);

            persons[i][2] = bmi;
        }
    }

    // Find BMI status of all persons
    public static String[] findBMIStatus(double[][] persons) {

        String[] status = new String[persons.length];

        double underweightLimit = 18.5;
        double normalLimit = 25.0;
        double overweightLimit = 40.0;

        for (int i = 0; i < persons.length; i++) {

            double bmi = persons[i][2];

            if (bmi < underweightLimit) {
                status[i] = "Underweight";
            } else if (bmi < normalLimit) {
                status[i] = "Normal";
            } else if (bmi < overweightLimit) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obese";
            }
        }

        return status;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int numberOfPersons = 10;
        int numberOfColumns = 3;

        // Store weight, height and BMI of 10 persons
        double[][] persons = new double[numberOfPersons][numberOfColumns];

        // Get weight and height from the user
        for (int i = 0; i < persons.length; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.print("Enter weight in kg: ");
            persons[i][0] = scanner.nextDouble();

            System.out.print("Enter height in cm: ");
            persons[i][1] = scanner.nextDouble();
        }

        // Calculate BMI
        calculateBMI(persons);

        // Get BMI status
        String[] status = findBMIStatus(persons);

        // Display BMI report
        System.out.println("\n----- BMI REPORT -----");

        for (int i = 0; i < persons.length; i++) {

            System.out.println("\nPerson " + (i + 1));
            System.out.println("Weight: " + persons[i][0] + " kg");
            System.out.println("Height: " + persons[i][1] + " cm");
            System.out.println("BMI: " + persons[i][2]);
            System.out.println("Status: " + status[i]);
        }

        scanner.close();
    }
}