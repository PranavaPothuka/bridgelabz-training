package com.capgemini.training.methods.Level3;

import java.util.Scanner;

public class CollinearPoints {
    // Slopes AB and BC compared by cross-multiplying, so no divide by zero
    static boolean checkBySlope(int x1, int y1, int x2, int y2, int x3, int y3) {
        return (long) (y2 - y1) * (x3 - x2) == (long) (y3 - y2) * (x2 - x1);
    }
    static boolean checkByArea(int x1, int y1, int x2, int y2, int x3, int y3) {
        double area = 0.5 * (x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2));
        return area == 0;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter x1 y1 x2 y2 x3 y3: ");
        int x1 = input.nextInt(), y1 = input.nextInt();
        int x2 = input.nextInt(), y2 = input.nextInt();
        int x3 = input.nextInt(), y3 = input.nextInt();
        System.out.println("Collinear (slope): " + checkBySlope(x1, y1, x2, y2, x3, y3));
        System.out.println("Collinear (area): " + checkByArea(x1, y1, x2, y2, x3, y3));
    }
}