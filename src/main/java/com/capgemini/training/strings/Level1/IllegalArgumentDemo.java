package com.capgemini.training.strings.Level1;

import java.util.Scanner;

public class IllegalArgumentDemo {

    public static void generateException(String text) {
        System.out.println(text.substring(4, 2));
    }

    public static void handleException(String text) {
        try {
            System.out.println(text.substring(4, 2));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid start and end indexes.");
        } catch (RuntimeException e) {
            System.out.println("Runtime exception occurred.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();

        handleException(text);
    }
}