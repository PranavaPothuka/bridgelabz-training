package com.capgemini.training.programmingelement;


import java.util.Scanner;

class FahrenheitToCelsius {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Take Fahrenheit temperature as input
        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        // Define conversion values
        double freezingPoint = 32;
        double conversionFactor = 5.0 / 9.0;

        // Convert Fahrenheit to Celsius
        double celsiusResult = (fahrenheit - freezingPoint) *
                conversionFactor;

        // Display result
        System.out.println("The " + fahrenheit + " Fahrenheit is " +
                celsiusResult + " Celsius");

        input.close();
    }
}

