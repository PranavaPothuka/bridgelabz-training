package com.capgemini.training.methods.Level3;

import java.util.Scanner;

public class StudentScorecard {
    static int[][] generateScores(int students) {
        int[][] scores = new int[students][3];
        for (int i = 0; i < students; i++)
            for (int j = 0; j < 3; j++)
                scores[i][j] = (int) (Math.random() * 90) + 10;
        return scores;
    }
    // Columns: total, average, percentage
    static double[][] calculateResults(int[][] scores) {
        double[][] results = new double[scores.length][3];
        for (int i = 0; i < scores.length; i++) {
            int total = scores[i][0] + scores[i][1] + scores[i][2];
            results[i][0] = total;
            results[i][1] = Math.round(total / 3.0 * 100) / 100.0;
            results[i][2] = Math.round(total / 300.0 * 100 * 100) / 100.0;
        }
        return results;
    }
    static char findGrade(double percentage) {
        if (percentage >= 80) return 'A';
        if (percentage >= 70) return 'B';
        if (percentage >= 60) return 'C';
        if (percentage >= 50) return 'D';
        if (percentage >= 40) return 'E';
        return 'R';
    }
    static void display(int[][] scores, double[][] results) {
        System.out.println("No\tPhy\tChem\tMath\tTotal\tAvg\tPercent\tGrade");
        for (int i = 0; i < scores.length; i++)
            System.out.println((i + 1) + "\t" + scores[i][0] + "\t" + scores[i][1] + "\t"
                    + scores[i][2] + "\t" + (int) results[i][0] + "\t" + results[i][1] + "\t"
                    + results[i][2] + "\t" + findGrade(results[i][2]));
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int[][] scores = generateScores(input.nextInt());
        display(scores, calculateResults(scores));
    }
}