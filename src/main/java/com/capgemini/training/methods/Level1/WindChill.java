package com.capgemini.training.methods.Level1;

import java.util.Scanner;

public class WindChill {

    // Calculate wind chill temperature
    public double calculateWindChill(double temperature, double windSpeed) {

        double windChill = 35.74 + (0.6215 * temperature)
                + ((0.4275 * temperature) - 35.75) * Math.pow(windSpeed, 0.16);

        return windChill;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        WindChill wind = new WindChill();

        System.out.print("Enter temperature: ");
        double temperature = scanner.nextDouble();

        System.out.print("Enter wind speed: ");
        double windSpeed = scanner.nextDouble();

        double result = wind.calculateWindChill(temperature, windSpeed);

        System.out.println("Wind Chill Temperature: " + result);

        scanner.close();
    }
}