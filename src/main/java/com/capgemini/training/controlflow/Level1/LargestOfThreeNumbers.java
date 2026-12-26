package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program checks which of the three numbers is the largest.
class LargestOfThreeNumbers {
    public static void main(String[] args) {

        // Getting three numbers from the user.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        // Comparing each number with the remaining two numbers.
        boolean isFirstLargest =
                number1 > number2 && number1 > number3;

        boolean isSecondLargest =
                number2 > number1 && number2 > number3;

        boolean isThirdLargest =
                number3 > number1 && number3 > number2;

        // Displaying which number is the largest.
        System.out.println("Is the first number the largest? "
                + isFirstLargest);

        System.out.println("Is the second number the largest? "
                + isSecondLargest);

        System.out.println("Is the third number the largest? "
                + isThirdLargest);

        input.close();
    }
}
