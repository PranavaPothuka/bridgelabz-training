package com.capgemini.training.strings.Level2;

import java.util.Scanner;

public class ShortestLongestWord {

    public static String[] splitWords(String text) {
        return text.split(" ");
    }

    public static int findLength(String word) {
        int count = 0;

        for (int i = 0; i < word.length(); i++) {
            count++;
        }

        return count;
    }

    public static String[] findWords(String[] words) {
        String shortest = words[0];
        String longest = words[0];

        for (int i = 1; i < words.length; i++) {
            if (findLength(words[i]) < findLength(shortest)) {
                shortest = words[i];
            }

            if (findLength(words[i]) > findLength(longest)) {
                longest = words[i];
            }
        }

        return new String[]{shortest, longest};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] words = splitWords(text);
        String[] result = findWords(words);

        System.out.println("Shortest word: " + result[0]);
        System.out.println("Longest word: " + result[1]);
    }
}