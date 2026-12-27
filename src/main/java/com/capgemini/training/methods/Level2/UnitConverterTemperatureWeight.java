package com.capgemini.training.methods.Level2;

import java.util.Scanner;

public class UnitConverterTemperatureWeight {

    public static double convertFahrenheitToCelsius(double fahrenheit) {
        double celsius = (fahrenheit - 32) * 5 / 9;
        return celsius;
    }

    public static double convertCelsiusToFahrenheit(double celsius) {
        double fahrenheit = (celsius * 9 / 5) + 32;
        return fahrenheit;
    }

    public static double convertPoundsToKilograms(double pounds) {
        double conversionFactor = 0.453592;
        return pounds * conversionFactor;
    }

    public static double convertKilogramsToPounds(double kilograms) {
        double conversionFactor = 2.20462;
        return kilograms * conversionFactor;
    }

    public static double convertGallonsToLiters(double gallons) {
        double conversionFactor = 3.78541;
        return gallons * conversionFactor;
    }

    public static double convertLitersToGallons(double liters) {
        double conversionFactor = 0.264172;
        return liters * conversionFactor;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Fahrenheit: ");
        double fahrenheit = scanner.nextDouble();

        System.out.print("Enter Celsius: ");
        double celsius = scanner.nextDouble();

        System.out.print("Enter pounds: ");
        double pounds = scanner.nextDouble();

        System.out.print("Enter kilograms: ");
        double kilograms = scanner.nextDouble();

        System.out.print("Enter gallons: ");
        double gallons = scanner.nextDouble();

        System.out.print("Enter liters: ");
        double liters = scanner.nextDouble();

        double celsiusResult = convertFahrenheitToCelsius(fahrenheit);
        double fahrenheitResult = convertCelsiusToFahrenheit(celsius);
        double kilogramsResult = convertPoundsToKilograms(pounds);
        double poundsResult = convertKilogramsToPounds(kilograms);
        double litersResult = convertGallonsToLiters(gallons);
        double gallonsResult = convertLitersToGallons(liters);

        System.out.println("Fahrenheit to Celsius: " + celsiusResult);
        System.out.println("Celsius to Fahrenheit: " + fahrenheitResult);
        System.out.println("Pounds to Kilograms: " + kilogramsResult);
        System.out.println("Kilograms to Pounds: " + poundsResult);
        System.out.println("Gallons to Liters: " + litersResult);
        System.out.println("Liters to Gallons: " + gallonsResult);

        scanner.close();
    }
}