package com.capgemini.training.strings.problemStatements;


import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    static int generateGuess(int min, int max) {
        Random random = new Random();
        return random.nextInt(max - min + 1) + min;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int min = 1;
        int max = 100;

        while (min <= max) {
            int guess = generateGuess(min, max);

            System.out.println("Computer Guess: " + guess);
            System.out.print("Enter H, L or C: ");
            char feedback = sc.next().toUpperCase().charAt(0);

            if (feedback == 'C') {
                System.out.println("Computer guessed correctly!");
                break;
            } else if (feedback == 'H') {
                max = guess - 1;
            } else if (feedback == 'L') {
                min = guess + 1;
            } else {
                System.out.println("Invalid input");
            }

            if (min > max) {
                System.out.println("Feedback may be incorrect.");
            }
        }
    }
}
