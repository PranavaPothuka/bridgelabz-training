package com.capgemini.training.programmingelement;


import java.util.Scanner;

class TravelComputation {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Take traveler name and city details
        System.out.print("Enter traveler name: ");
        String name = input.nextLine();

        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        // Take distance inputs in miles
        System.out.print("Enter distance from starting city to via city: ");
        double distanceFromToVia = input.nextDouble();

        System.out.print("Enter distance from via city to destination: ");
        double distanceViaToFinalCity = input.nextDouble();

        // Take travel time inputs in minutes
        System.out.print("Enter first travel time in minutes: ");
        int timeFromToVia = input.nextInt();

        System.out.print("Enter second travel time in minutes: ");
        int timeViaToFinalCity = input.nextInt();

        // Calculate total distance and time
        double totalDistance = distanceFromToVia +
                distanceViaToFinalCity;

        int totalTime = timeFromToVia + timeViaToFinalCity;

        // Display travel details
        System.out.println("The Total Distance travelled by " +
                name + " from " + fromCity +
                " to " + toCity + " via " + viaCity +
                " is " + totalDistance + " miles and " +
                "the Total Time taken is " +
                totalTime + " minutes");

        input.close();
    }
}
