package com.capgemini.training.strings.Level3;

import java.util.Scanner;

public class CardDistribution {

    public static String[] createDeck() {
        String[] suits = {
                "Hearts", "Diamonds", "Clubs", "Spades"
        };

        String[] ranks = {
                "2", "3", "4", "5", "6", "7",
                "8", "9", "10", "Jack", "Queen", "King", "Ace"
        };

        String[] deck = new String[52];
        int index = 0;

        for (int i = 0; i < suits.length; i++) {
            for (int j = 0; j < ranks.length; j++) {
                deck[index] = ranks[j] + " of " + suits[i];
                index++;
            }
        }

        return deck;
    }

    public static void shuffleDeck(String[] deck) {
        for (int i = 0; i < deck.length; i++) {
            int random = i + (int) (Math.random() * (deck.length - i));

            String temp = deck[i];
            deck[i] = deck[random];
            deck[random] = temp;
        }
    }

    public static String[][] distributeCards(String[] deck,
                                             int players, int cards) {
        if (players * cards > deck.length) {
            return null;
        }

        String[][] result = new String[players][cards];
        int index = 0;

        for (int i = 0; i < players; i++) {
            for (int j = 0; j < cards; j++) {
                result[i][j] = deck[index];
                index++;
            }
        }

        return result;
    }

    public static void displayCards(String[][] players) {
        for (int i = 0; i < players.length; i++) {
            System.out.println("\nPlayer " + (i + 1) + ":");

            for (int j = 0; j < players[i].length; j++) {
                System.out.println(players[i][j]);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of players: ");
        int players = sc.nextInt();

        System.out.print("Enter cards per player: ");
        int cards = sc.nextInt();

        if (players <= 0 || cards <= 0) {
            System.out.println("Invalid input");
            return;
        }

        String[] deck = createDeck();

        shuffleDeck(deck);

        String[][] result = distributeCards(deck, players, cards);

        if (result == null) {
            System.out.println("Not enough cards to distribute.");
        } else {
            displayCards(result);
        }
    }
}