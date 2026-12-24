package com.capgemini.training.programmingelement;


import java.util.Scanner;

class PoundToKilogram {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Take weight in pounds
        System.out.print("Enter weight in pounds: ");
        double weightInPounds = input.nextDouble();

        // Define conversion factor
        double conversionFactor = 2.2;

        // Convert pounds into kilograms
        double weightInKg = weightInPounds / conversionFactor;

        // Display result
        System.out.println("The weight of the person in pound is " +
                weightInPounds + " and in kg is " +
                weightInKg);

        input.close();
    }
}
