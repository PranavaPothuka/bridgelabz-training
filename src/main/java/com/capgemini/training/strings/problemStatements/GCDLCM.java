package com.capgemini.training.strings.problemStatements;


import java.util.Scanner;

public class GCDLCM {

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    static int lcm(int a, int b) {
        return Math.abs(a / gcd(a, b) * b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (a == 0 && b == 0) {
            System.out.println("GCD and LCM are undefined");
        } else {
            System.out.println("GCD: " + gcd(Math.abs(a), Math.abs(b)));
            System.out.println("LCM: " + lcm(a, b));
        }
    }
}
