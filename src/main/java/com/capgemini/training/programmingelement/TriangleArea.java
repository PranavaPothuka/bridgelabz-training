package com.capgemini.training.programmingelement;


import java.util.Scanner;

class TriangleArea {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter base in inches: ");
        double base = input.nextDouble();

        System.out.print("Enter height in inches: ");
        double height = input.nextDouble();

        double areaInSquareInches = 0.5 * base * height;

        double cmPerInch = 2.54;
        double areaInSquareCm = areaInSquareInches *
                cmPerInch * cmPerInch;

        System.out.println("The area of triangle in square inches is " +
                areaInSquareInches +
                " and in square centimeters is " +
                areaInSquareCm);

        input.close();
    }
}
