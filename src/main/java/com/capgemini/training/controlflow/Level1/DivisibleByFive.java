package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program checks whether a number is divisible by 5.
class DivisibleByFive {
    public static void main(String[] args) {

        // Taking input from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Checking whether the number is divisible by 5.
        boolean isDivisible = number % 5 == 0;

        // Displaying the result.
        System.out.println("Is the number " + number +
                " divisible by 5? " + isDivisible);

        input.close();
    }
}
