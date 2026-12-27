package com.capgemini.training.methods.Level1;

import java.util.Scanner;

public class SimpleInterest {

    // Calculate simple interest
    public double calculateSimpleInterest(double principal, double rate, double time) {
        double simpleInterest = (principal * rate * time) / 100;
        return simpleInterest;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        SimpleInterest interest = new SimpleInterest();

        System.out.print("Enter Principal: ");
        double principal = scanner.nextDouble();

        System.out.print("Enter Rate: ");
        double rate = scanner.nextDouble();

        System.out.print("Enter Time: ");
        double time = scanner.nextDouble();

        double result = interest.calculateSimpleInterest(principal, rate, time);

        System.out.println("The Simple Interest is " + result +
                " for Principal " + principal +
                ", Rate of Interest " + rate +
                " and Time " + time);

        scanner.close();
    }
}