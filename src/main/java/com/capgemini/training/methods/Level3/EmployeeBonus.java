package com.capgemini.training.methods.Level3;

public class EmployeeBonus {
    // Column 0: salary, column 1: years of service
    static int[][] generateData(int count) {
        int[][] data = new int[count][2];
        for (int i = 0; i < count; i++) {
            data[i][0] = (int) (Math.random() * 90000) + 10000;
            data[i][1] = (int) (Math.random() * 10) + 1;
        }
        return data;
    }
    // Column 0: new salary, column 1: bonus
    static double[][] calculateBonus(int[][] data) {
        double[][] result = new double[data.length][2];
        for (int i = 0; i < data.length; i++) {
            double rate = data[i][1] > 5 ? 0.05 : 0.02;
            result[i][1] = data[i][0] * rate;
            result[i][0] = data[i][0] + result[i][1];
        }
        return result;
    }
    static void display(int[][] data, double[][] result) {
        double totalOld = 0, totalNew = 0, totalBonus = 0;
        System.out.println("Emp\tYears\tOld Salary\tBonus\t\tNew Salary");
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%d\t%d\t%d\t\t%.2f\t\t%.2f%n",
                    i + 1, data[i][1], data[i][0], result[i][1], result[i][0]);
            totalOld += data[i][0];
            totalNew += result[i][0];
            totalBonus += result[i][1];
        }
        System.out.printf("Total old salary: %.2f%n", totalOld);
        System.out.printf("Total new salary: %.2f%n", totalNew);
        System.out.printf("Total bonus: %.2f%n", totalBonus);
    }
    public static void main(String[] args) {
        int[][] data = generateData(10);
        display(data, calculateBonus(data));
    }
}