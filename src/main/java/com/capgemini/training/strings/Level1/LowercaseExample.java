package com.capgemini.training.strings.Level1;

import java.util.Scanner;

public class LowercaseExample {

    public static String convertToLowercase(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32);
            }

            result = result + ch;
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

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        String result1 = convertToLowercase(text);
        String result2 = text.toLowerCase();

        System.out.println("Using charAt: " + result1);
        System.out.println("Using toLowerCase: " + result2);
        System.out.println("Comparison: " + compare(result1, result2));
    }
}