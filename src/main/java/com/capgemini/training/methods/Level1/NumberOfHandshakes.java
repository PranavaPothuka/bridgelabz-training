package com.capgemini.training.methods.Level1;

import java.util.Scanner;

public class NumberOfHandshakes {

    // Calculate the maximum number of handshakes
    public int calculateHandshakes(int numberOfStudents) {
        int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;
        return handshakes;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        NumberOfHandshakes handshake = new NumberOfHandshakes();

        System.out.print("Enter number of students: ");
        int numberOfStudents = scanner.nextInt();

        int result = handshake.calculateHandshakes(numberOfStudents);

        System.out.println("Maximum number of handshakes: " + result);

        scanner.close();
    }
}