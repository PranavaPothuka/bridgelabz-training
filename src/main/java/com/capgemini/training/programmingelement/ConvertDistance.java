package com.capgemini.training.programmingelement;


import java.util.Scanner;

class ConvertDistance {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double km;
        double conversionFactor = 1.6;

        System.out.print("Enter distance in kilometers: ");
        km = input.nextDouble();

        double miles = km / conversionFactor;

        System.out.println("The total miles is " + miles +
                " mile for the given " + km + " km");

        input.close();
    }
}
