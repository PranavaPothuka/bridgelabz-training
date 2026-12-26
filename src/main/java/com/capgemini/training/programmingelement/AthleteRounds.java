package com.capgemini.training.programmingelement;


import java.util.Scanner;

class AthleteRounds {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Take three sides of triangular park
        System.out.print("Enter first side in meters: ");
        double side1 = input.nextDouble();

        System.out.print("Enter second side in meters: ");
        double side2 = input.nextDouble();

        System.out.print("Enter third side in meters: ");
        double side3 = input.nextDouble();

        // Calculate perimeter of triangular park
        double perimeter = side1 + side2 + side3;

        // Convert 5 km into meters
        double totalDistance = 5 * 1000;

        // Calculate number of rounds
        double rounds = totalDistance / perimeter;

        // Display result
        System.out.println("The total number of rounds the athlete " +
                "will run is " + rounds +
                " to complete 5 km");

        input.close();
    }
}
