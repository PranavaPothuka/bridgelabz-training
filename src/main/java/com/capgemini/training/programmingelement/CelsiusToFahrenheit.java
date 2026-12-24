package com.capgemini.training.programmingelement;


import java.util.Scanner;

class CelsiusToFahrenheit {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Take Celsius temperature as input
        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        // Define conversion values
        double conversionFactor = 9.0 / 5.0;
        double freezingPoint = 32;

        // Convert Celsius to Fahrenheit
        double fahrenheitResult = (celsius * conversionFactor) +
                freezingPoint;

        // Display result
        System.out.println("The " + celsius + " Celsius is " +
                fahrenheitResult + " Fahrenheit");

        input.close();
    }
}
