package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program identifies odd and even numbers from one to n.
class OddEvenNumbers {
    public static void main(String[] args) {

        // Taking the limit from the user.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Checking whether the entered number is natural.
        if (number > 0) {

            // Checking every number from one to the given limit.
            for (int counter = 1; counter <= number; counter++) {

                // Checking whether the current number is even or odd.
                if (counter % 2 == 0) {
                    System.out.println(counter + " is an even number.");
                } else {
                    System.out.println(counter + " is an odd number.");
                }
            }

        } else {

            // Displaying a message for invalid input.
            System.out.println("Please enter a natural number.");
        }

        input.close();
    }
}
