package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program performs a rocket countdown using a for loop.
class RocketCountdownFor {
    public static void main(String[] args) {

        // Taking the starting countdown number from the user.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter countdown starting number: ");
        int counter = input.nextInt();

        // Counting down from the entered number to one.
        for (int i = counter; i >= 1; i--) {

            System.out.println(i);
        }

        // Displaying the launch message after the countdown.
        System.out.println("Rocket launched!");

        input.close();
    }
}
