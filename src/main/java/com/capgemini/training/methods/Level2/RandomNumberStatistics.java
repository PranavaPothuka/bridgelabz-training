package com.capgemini.training.methods.Level2;

public class RandomNumberStatistics {

    // Generate an array of 4-digit random numbers
    public static int[] generate4DigitRandomArray(int size) {
        int[] numbers = new int[size];

        int minimumNumber = 1000;
        int randomRange = 9000;

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * randomRange) + minimumNumber;
        }

        return numbers;
    }

    // Find average, minimum and maximum
    public static double[] findAverageMinMax(int[] numbers) {

        int sum = 0;
        int minimum = numbers[0];
        int maximum = numbers[0];

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];

            minimum = (int) Math.min(minimum, numbers[i]);
            maximum = (int) Math.max(maximum, numbers[i]);
        }

        double average = (double) sum / numbers.length;

        return new double[]{average, minimum, maximum};
    }

    public static void main(String[] args) {

        int size = 5;

        int[] numbers = generate4DigitRandomArray(size);

        System.out.println("Random Numbers:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        double[] result = findAverageMinMax(numbers);

        System.out.println("\nAverage: " + result[0]);
        System.out.println("Minimum: " + result[1]);
        System.out.println("Maximum: " + result[2]);
    }
}