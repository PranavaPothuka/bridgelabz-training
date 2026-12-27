package com.capgemini.training.methods.Level2;

import java.util.Scanner;

public class UnitConverterDistance {

    public static double convertKmToMiles(double km) {
        double conversionFactor = 0.621371;
        return km * conversionFactor;
    }

    public static double convertMilesToKm(double miles) {
        double conversionFactor = 1.60934;
        return miles * conversionFactor;
    }

    public static double convertMetersToFeet(double meters) {
        double conversionFactor = 3.28084;
        return meters * conversionFactor;
    }

    public static double convertFeetToMeters(double feet) {
        double conversionFactor = 0.3048;
        return feet * conversionFactor;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter kilometers: ");
        double km = scanner.nextDouble();

        System.out.print("Enter miles: ");
        double miles = scanner.nextDouble();

        System.out.print("Enter meters: ");
        double meters = scanner.nextDouble();

        System.out.print("Enter feet: ");
        double feet = scanner.nextDouble();

        double milesResult = convertKmToMiles(km);
        double kmResult = convertMilesToKm(miles);
        double feetResult = convertMetersToFeet(meters);
        double metersResult = convertFeetToMeters(feet);

        System.out.println("Kilometers to Miles: " + milesResult);
        System.out.println("Miles to Kilometers: " + kmResult);
        System.out.println("Meters to Feet: " + feetResult);
        System.out.println("Feet to Meters: " + metersResult);

        scanner.close();
    }
}