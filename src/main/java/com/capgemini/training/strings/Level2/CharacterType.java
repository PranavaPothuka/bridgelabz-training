package com.capgemini.training.strings.Level2;

import java.util.Scanner;

public class CharacterType {

    public static String checkCharacter(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            ch = (char) (ch + 32);
        }

        if (ch < 'a' || ch > 'z') {
            return "Not a Letter";
        }

        if (ch == 'a' || ch == 'e' || ch == 'i'
                || ch == 'o' || ch == 'u') {
            return "Vowel";
        }

        return "Consonant";
    }

    public static String[][] getResult(String text) {
        String[][] result = new String[text.length()][2];

        for (int i = 0; i < text.length(); i++) {
            result[i][0] = String.valueOf(text.charAt(i));
            result[i][1] = checkCharacter(text.charAt(i));
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        String[][] result = getResult(text);

        System.out.println("Character\tType");

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + "\t\t"
                    + result[i][1]);
        }
    }
}