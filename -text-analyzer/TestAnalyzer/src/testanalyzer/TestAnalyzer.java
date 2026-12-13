/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testanalyzer;

import java.util.Scanner;

/**
 *
 * @author Nadeeshani
 */
public class TestAnalyzer {

    /**
     * @param args the command line arguments
     */
     public static String[] getWords(String sentence) {
        String trimmed = sentence.trim();
        if (trimmed.length() == 0) {
            return new String[0];
        }
        return trimmed.split("\\s+");
    }

    /**
     * Counts the words in a sentence.
     *
     * @param sentence the sentence to analyse
     * @return the number of words (0 for an empty sentence)
     */
    public static int countWords(String sentence) {
        return getWords(sentence).length;
    }

    /**
     * Counts every character in the sentence, including spaces.
     *
     * @param sentence the sentence to analyse
     * @return the total number of characters
     */
    public static int countAllChars(String sentence) {
        return sentence.length();
    }

    /**
     * Counts the characters in the sentence, excluding spaces.
     *
     * @param sentence the sentence to analyse
     * @return the number of non-space characters
     */
    public static int countCharsNoSpaces(String sentence) {
        int count = 0;
        for (int i = 0; i < sentence.length(); i++) {
            if (sentence.charAt(i) != ' ') {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the vowels (a, e, i, o, u) in the sentence, ignoring case.
     *
     * @param sentence the sentence to analyse
     * @return the number of vowels
     */
    public static int countVowels(String sentence) {
        String lower = sentence.toLowerCase();
        int count = 0;
        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the longest word in the sentence. If several words share the
     * longest length, the first one is returned.
     *
     * @param sentence the sentence to analyse
     * @return the longest word, or "N/A" if the sentence has no words
     */
    public static String findLongestWord(String sentence) {
        String[] words = getWords(sentence);
        if (words.length == 0) {
            return "N/A";
        }
        String longest = words[0];
        for (int i = 1; i < words.length; i++) {
            if (words[i].length() > longest.length()) {
                longest = words[i];
            }
        }
        return longest;
    }

    /**
     * Finds the shortest word in the sentence. If several words share the
     * shortest length, the first one is returned.
     *
     * @param sentence the sentence to analyse
     * @return the shortest word, or "N/A" if the sentence has no words
     */
    public static String findShortestWord(String sentence) {
        String[] words = getWords(sentence);
        if (words.length == 0) {
            return "N/A";
        }
        String shortest = words[0];
        for (int i = 1; i < words.length; i++) {
            if (words[i].length() < shortest.length()) {
                shortest = words[i];
            }
        }
        return shortest;
    }

    /**
     * Counts how many times a character appears in the sentence,
     * ignoring case.
     *
     * @param sentence the sentence to search
     * @param target   the character to look for
     * @return the number of occurrences
     */
    public static int countChar(String sentence, char target) {
        String lower = sentence.toLowerCase();
        char t = Character.toLowerCase(target);
        int count = 0;
        for (int i = 0; i < lower.length(); i++) {
            if (lower.charAt(i) == t) {
                count++;
            }
        }
        return count;
    }

    /**
     * Prints the full analysis report. Shows a friendly message if the
     * sentence is empty, and skips the character search if none was entered.
     *
     * @param sentence    the sentence to analyse
     * @param searchInput the text typed for the character search; only the
     *                    first non-space character is used
     */
    public static void printReport(String sentence, String searchInput) {
        System.out.println();
        System.out.println("--- Text Analysis ---");

        if (sentence.trim().length() == 0) {
            System.out.println("The sentence is empty. Nothing to analyse.");
            return;
        }

        System.out.println("Words:                 " + countWords(sentence));
        System.out.println("Characters (all):      " + countAllChars(sentence));
        System.out.println("Characters (no space): " + countCharsNoSpaces(sentence));
        System.out.println("Vowels:                " + countVowels(sentence));
        System.out.println("Longest word:          " + findLongestWord(sentence));
        System.out.println("Shortest word:         " + findShortestWord(sentence));

        String search = searchInput.trim();
        if (search.length() == 0) {
            System.out.println("Character search:      no character entered");
        } else {
            char target = search.charAt(0);
            System.out.println("Occurrences of '" + target + "':   " + countChar(sentence, target));
        }
    }

    
    public static void main(String[] args) {
        // TODO code application logic here
       //System.out.print("");
       Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        System.out.print("Enter a character to search for: ");
        String searchInput = input.nextLine();

        printReport(sentence, searchInput);
        input.close();
    }
    
}
