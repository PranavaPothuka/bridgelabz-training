package com.capgemini.training.strings.Level3;

import java.util.Scanner;

public class PalindromeCheck {

    // Logic 1: Using loops
    public static boolean checkLoop(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    // Logic 2: Using recursion
    public static boolean checkRecursion(String text,
                                         int start, int end) {
        if (start >= end) {
            return true;
        }

        if (text.charAt(start) != text.charAt(end)) {
            return false;
        }

        return checkRecursion(text, start + 1, end - 1);
    }

    // Logic 3: Using character arrays
    public static boolean checkArray(String text) {
        char[] original = text.toCharArray();
        char[] reverse = new char[text.length()];

        for (int i = 0; i < text.length(); i++) {
            reverse[i] = text.charAt(text.length() - 1 - i);
        }

        for (int i = 0; i < original.length; i++) {
            if (original[i] != reverse[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        System.out.println("Using loop: "
                + checkLoop(text));

        System.out.println("Using recursion: "
                + checkRecursion(text, 0, text.length() - 1));

        System.out.println("Using arrays: "
                + checkArray(text));
    }
}