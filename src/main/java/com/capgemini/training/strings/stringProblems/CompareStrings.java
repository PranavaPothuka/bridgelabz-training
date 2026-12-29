
package com.capgemini.training.strings.stringProblems;

import java.util.Scanner;

public class CompareStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        int i = 0;
        int result = 0;

        while (i < str1.length() && i < str2.length()) {
            if (str1.charAt(i) != str2.charAt(i)) {
                result = str1.charAt(i) - str2.charAt(i);
                break;
            }
            i++;
        }

        if (result == 0) {
            result = str1.length() - str2.length();
        }

        if (result < 0) {
            System.out.println(str1 + " comes before " + str2);
        } else if (result > 0) {
            System.out.println(str2 + " comes before " + str1);
        } else {
            System.out.println("Both strings are equal");
        }
    }
}
