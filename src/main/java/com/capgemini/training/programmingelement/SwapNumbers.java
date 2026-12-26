package com.capgemini.training.programmingelement;


import java.util.Scanner;

class SwapNumbers {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Take two numbers as input
        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        // Swap numbers using a temporary variable
        int temporary = number1;

        number1 = number2;
        number2 = temporary;

        // Display swapped numbers
        System.out.println("The swapped numbers are " +
                number1 + " and " + number2);

        input.close();
    }
}
