package com.capgemini.training.controlflow.Level3;

import java.util.Scanner;

class PrimeNumber {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.println("Enter a number:");
        int number = input.nextInt();

        // Initialize prime status
        boolean isPrime = true;

        // Check whether number is greater than 1
        if (number > 1) {

            // Check divisibility from 2 to number - 1
            for (int i = 2; i < number; i++) {

                // Check whether number is divisible by i
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            // Display prime result
            if (isPrime) {
                System.out.println(number + " is a Prime Number");
            } else {
                System.out.println(number + " is not a Prime Number");
            }

        } else {
            System.out.println(number + " is not a Prime Number");
        }

        // Close Scanner
        input.close();
    }
}