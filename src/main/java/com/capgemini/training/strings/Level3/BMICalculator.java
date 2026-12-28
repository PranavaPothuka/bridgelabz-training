package com.capgemini.training.strings.Level3;

import java.util.Scanner;

public class BMICalculator {

    public static String getStatus(double bmi) {
        if (bmi < 18.5)
            return "Underweight";
        else if (bmi < 25)
            return "Normal";
        else if (bmi < 40)
            return "Overweight";
        else
            return "Obese";
    }

    public static String[][] calculateBMI(double[][] people) {
        String[][] result = new String[10][4];

        for (int i = 0; i < 10; i++) {
            double weight = people[i][0];
            double height = people[i][1] / 100;
            double bmi = weight / (height * height);

            result[i][0] = String.valueOf(weight);
            result[i][1] = String.valueOf(people[i][1]);
            result[i][2] = String.format("%.2f", bmi);
            result[i][3] = getStatus(bmi);
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] people = new double[10][2];

        for (int i = 0; i < 10; i++) {
            System.out.print("Enter weight in kg: ");
            people[i][0] = sc.nextDouble();

            System.out.print("Enter height in cm: ");
            people[i][1] = sc.nextDouble();
        }

        String[][] result = calculateBMI(people);

        System.out.println("Weight\tHeight\tBMI\tStatus");

        for (int i = 0; i < 10; i++) {
            System.out.println(result[i][0] + "\t"
                    + result[i][1] + "\t"
                    + result[i][2] + "\t"
                    + result[i][3]);
        }
    }
}