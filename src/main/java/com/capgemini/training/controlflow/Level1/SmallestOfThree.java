package com.capgemini.training.controlflow.Level1;

import java.util.Scanner;

// Class to check whether the first number is the smallest
class SmallestOfThree {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get three numbers from user
        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        // Check whether first number is smaller than the other two
        boolean isFirstSmallest =
                number1 < number2 && number1 < number3;

        // Display result
        System.out.println("Is the first number the smallest? "
                + isFirstSmallest);

        // Close Scanner
        input.close();
    }
}
