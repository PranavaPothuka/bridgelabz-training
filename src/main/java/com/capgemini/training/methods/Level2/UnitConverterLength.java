package com.capgemini.training.methods.Level2;

import java.util.Scanner;

public class UnitConverterLength {

    public static double convertYardsToFeet(double yards) {
        double conversionFactor = 3;
        return yards * conversionFactor;
    }

    public static double convertFeetToYards(double feet) {
        double conversionFactor = 0.333333;
        return feet * conversionFactor;
    }

    public static double convertMetersToInches(double meters) {
        double conversionFactor = 39.3701;
        return meters * conversionFactor;
    }

    public static double convertInchesToMeters(double inches) {
        double conversionFactor = 0.0254;
        return inches * conversionFactor;
    }

    public static double convertInchesToCm(double inches) {
        double conversionFactor = 2.54;
        return inches * conversionFactor;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter yards: ");
        double yards = scanner.nextDouble();

        System.out.print("Enter feet: ");
        double feet = scanner.nextDouble();

        System.out.print("Enter meters: ");
        double meters = scanner.nextDouble();

        System.out.print("Enter inches: ");
        double inches = scanner.nextDouble();

        double feetResult = convertYardsToFeet(yards);
        double yardsResult = convertFeetToYards(feet);
        double inchesResult = convertMetersToInches(meters);
        double metersResult = convertInchesToMeters(inches);
        double cmResult = convertInchesToCm(inches);

        System.out.println("Yards to Feet: " + feetResult);
        System.out.println("Feet to Yards: " + yardsResult);
        System.out.println("Meters to Inches: " + inchesResult);
        System.out.println("Inches to Meters: " + metersResult);
        System.out.println("Inches to Centimeters: " + cmResult);

        scanner.close();
    }
}