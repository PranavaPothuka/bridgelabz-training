package com.capgemini.training.programmingelement;


import java.util.Scanner;

class HandshakeCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        int totalHandshakes = (numberOfStudents *
                (numberOfStudents - 1)) / 2;

        System.out.println("The maximum number of possible handshakes " +
                "among " + numberOfStudents +
                " students is " + totalHandshakes);

        input.close();
    }
}

