package com.capgemini.training.strings.Level1;

import java.util.Scanner;

public class StringToCharArray {

    public static char[] convert(String text) {
        char[] result = new char[text.length()];

        for (int i = 0; i < text.length(); i++) {
            result[i] = text.charAt(i);
        }

        return result;
    }

    public static boolean compare(char[] a, char[] b) {
        if (a.length != b.length) {
            return false;
        }

        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();

        char[] result1 = convert(text);
        char[] result2 = text.toCharArray();

        System.out.println("Using user-defined method:");
        System.out.println(result1);

        System.out.println("Using toCharArray:");
        System.out.println(result2);

        System.out.println("Comparison: " + compare(result1, result2));
    }
}