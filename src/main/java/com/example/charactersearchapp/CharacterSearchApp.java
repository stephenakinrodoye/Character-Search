package com.example.charactersearchapp;

import java.util.Scanner;

public class CharacterSearchApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input a line of text
        System.out.print("Enter a line of text: ");
        String text = input.nextLine();

        // Input a search character
        System.out.print("Enter a character to search: ");
        char searchChar = input.next().charAt(0);

        // Convert the text and searchChar to lowercase (case-insensitive comparison)
        String lowerText = text.toLowerCase();
        char lowerSearchChar = Character.toLowerCase(searchChar);

        // Count occurrences using indexOf
        int index = lowerText.indexOf(lowerSearchChar);
        int count = 0;
        while (index != -1) {
            count++;
            index = lowerText.indexOf(lowerSearchChar, index + 1);
        }

        System.out.println("\nThe character '" + searchChar + "' occurred " + count + " times in the text.");

        // Count totals for each letter (a–z) and store in array
        int[] totals = new int[26];  // one slot for each letter
        for (int i = 0; i < lowerText.length(); i++) {
            char c = lowerText.charAt(i);
            if (c >= 'a' && c <= 'z') {
                totals[c - 'a']++;
            }
        }

        // Print results in tabular format
        System.out.println("\nLetter\tCount");
        System.out.println("------\t-----");
        for (int i = 0; i < totals.length; i++) {
            char letter = (char) ('a' + i);
            System.out.println(letter + "\t" + totals[i]);
        }

        input.close();
    }
}

