package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program performs a rocket countdown using a while loop.
class RocketCountdownWhile {
    public static void main(String[] args) {

        // Taking the starting countdown number from the user.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter countdown starting number: ");
        int counter = input.nextInt();

        // Printing numbers in reverse order until the counter reaches zero.
        while (counter >= 1) {

            System.out.println(counter);

            // Decreasing the counter by one after every iteration.
            counter--;
        }

        // Displaying the launch message.
        System.out.println("Rocket launched!");

        input.close();
    }
}
