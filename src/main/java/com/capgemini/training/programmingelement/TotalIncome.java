package com.capgemini.training.programmingelement;


import java.util.Scanner;

class TotalIncome {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Take salary and bonus as input
        System.out.print("Enter salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter bonus: ");
        double bonus = input.nextDouble();

        // Calculate total income
        double totalIncome = salary + bonus;

        // Display result
        System.out.println("The salary is INR " + salary +
                " and bonus is INR " + bonus +
                ". Hence Total Income is INR " +
                totalIncome);

        input.close();
    }
}
