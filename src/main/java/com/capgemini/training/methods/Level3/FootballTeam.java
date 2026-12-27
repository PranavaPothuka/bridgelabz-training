package com.capgemini.training.methods.Level3;

public class FootballTeam {
    static int findSum(int[] heights) {
        int sum = 0;
        for (int height : heights) sum += height;
        return sum;
    }
    static double findMean(int[] heights) {
        return (double) findSum(heights) / heights.length;
    }
    static int findShortest(int[] heights) {
        int shortest = heights[0];
        for (int height : heights) shortest = Math.min(shortest, height);
        return shortest;
    }
    static int findTallest(int[] heights) {
        int tallest = heights[0];
        for (int height : heights) tallest = Math.max(tallest, height);
        return tallest;
    }
    public static void main(String[] args) {
        int[] heights = new int[11];
        for (int i = 0; i < heights.length; i++) {
            heights[i] = (int) (Math.random() * 101) + 150;
            System.out.println("Player " + (i + 1) + ": " + heights[i] + " cm");
        }
        System.out.println("Shortest: " + findShortest(heights));
        System.out.println("Tallest: " + findTallest(heights));
        System.out.printf("Mean: %.2f%n", findMean(heights));
    }
}