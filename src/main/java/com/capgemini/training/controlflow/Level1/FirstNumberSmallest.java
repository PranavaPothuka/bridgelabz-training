package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program checks whether the first number is the smallest.
class FirstNumberSmallest {
    public static void main(String[] args) {

        // Taking three numbers from the user.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        // Checking whether the first number is smaller than the other two.
        boolean isFirstSmallest =
                number1 < number2 && number1 < number3;

        // Printing the result.
        System.out.println("Is the first number the smallest? "
                + isFirstSmallest);

        input.close();
    }
}

