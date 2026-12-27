package com.capgemini.training.methods.Level1;

import java.util.Scanner;

public class TriangularPark {

    // Calculate the number of rounds needed
    public double calculateRounds(double side1, double side2, double side3) {
        double perimeter = side1 + side2 + side3;
        double totalDistance = 5000;
        double rounds = totalDistance / perimeter;

        return rounds;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TriangularPark park = new TriangularPark();

        System.out.print("Enter first side: ");
        double side1 = scanner.nextDouble();

        System.out.print("Enter second side: ");
        double side2 = scanner.nextDouble();

        System.out.print("Enter third side: ");
        double side3 = scanner.nextDouble();

        double rounds = park.calculateRounds(side1, side2, side3);

        System.out.println("Number of rounds required: " + rounds);

        scanner.close();
    }
}