package com.capgemini.training.strings.Level2;

import java.util.Scanner;

public class WordLengths {

    public static String[] splitWords(String text) {
        String[] words = new String[20];
        String word = "";
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch != ' ') {
                word = word + ch;
            } else if (!word.isEmpty()) {
                words[count] = word;
                count++;
                word = "";
            }
        }

        if (!word.isEmpty()) {
            words[count] = word;
            count++;
        }

        String[] result = new String[count];

        for (int i = 0; i < count; i++) {
            result[i] = words[i];
        }

        return result;
    }

    public static int findLength(String word) {
        int count = 0;

        try {
            while (true) {
                word.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            return count;
        }
    }

    public static String[][] getWordLengths(String[] words) {
        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] words = splitWords(text);
        String[][] result = getWordLengths(words);

        System.out.println("Word\tLength");

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + "\t"
                    + Integer.parseInt(result[i][1]));
        }
    }
}