package com.capgemini.training.strings.Level2;

import java.util.Scanner;

public class StringSplit {

    public static String[] splitWords(String text) {
        int count = 1;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                count++;
            }
        }

        String[] words = new String[count];
        String word = "";
        int j = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != ' ') {
                word = word + text.charAt(i);
            } else {
                words[j] = word;
                j++;
                word = "";
            }
        }

        words[j] = word;
        return words;
    }

    public static boolean compare(String[] a, String[] b) {
        if (a.length != b.length) {
            return false;
        }

        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i])) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] result1 = splitWords(text);
        String[] result2 = text.split(" ");

        System.out.println("Using charAt:");

        for (String word : result1) {
            System.out.println(word);
        }

        System.out.println("Comparison: " + compare(result1, result2));
    }
}