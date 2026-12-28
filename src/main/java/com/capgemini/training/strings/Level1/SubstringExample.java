package com.capgemini.training.strings.Level1;

import java.util.Scanner;

public class SubstringExample {

    public static String createSubstring(String text, int start, int end) {
        String result = "";

        for (int i = start; i < end; i++) {
            result = result + text.charAt(i);
        }

        return result;
    }

    public static boolean compare(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }

        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();

        System.out.print("Enter start index: ");
        int start = sc.nextInt();

        System.out.print("Enter end index: ");
        int end = sc.nextInt();

        String result1 = createSubstring(text, start, end);
        String result2 = text.substring(start, end);

        System.out.println("Using charAt: " + result1);
        System.out.println("Using substring: " + result2);
        System.out.println("Comparison: " + compare(result1, result2));
    }
}