package com.capgemini.training.strings.Level3;

import java.util.Scanner;

public class UniqueCharacters {

    public static char[] findUnique(String text) {
        char[] temp = new char[text.length()];
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (text.charAt(i) == temp[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                temp[count] = text.charAt(i);
                count++;
            }
        }

        char[] result = new char[count];

        for (int i = 0; i < count; i++) {
            result[i] = temp[i];
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        char[] result = findUnique(text);

        System.out.println("Unique characters:");

        for (char ch : result) {
            System.out.print(ch + " ");
        }
    }
}