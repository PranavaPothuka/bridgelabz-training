package com.capgemini.training.programmingelement;


import java.util.Scanner;

class SimpleInterest {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Take principal, rate and time as input
        System.out.print("Enter principal amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter rate of interest: ");
        double rate = input.nextDouble();

        System.out.print("Enter time in years: ");
        double time = input.nextDouble();

        // Calculate simple interest
        double simpleInterest = (principal * rate * time) / 100;

        // Display result
        System.out.println("The Simple Interest is INR " +
                simpleInterest +
                " for Principal INR " + principal +
                ", Rate of Interest " + rate +
                "% and Time " + time + " years");

        input.close();
    }
}

