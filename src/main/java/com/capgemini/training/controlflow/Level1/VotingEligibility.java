package com.capgemini.training.controlflow.Level1;


import java.util.Scanner;

// This program checks whether a person is eligible to vote.
class VotingEligibility {
    public static void main(String[] args) {

        // Taking the person's age as input.
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        // Checking whether the person has completed 18 years.
        if (age >= 18) {

            System.out.println("The person's age is " + age
                    + " and can vote.");

        } else {

            System.out.println("The person's age is " + age
                    + " and cannot vote.");
        }

        input.close();
    }
}
