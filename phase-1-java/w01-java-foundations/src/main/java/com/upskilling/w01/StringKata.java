package com.upskilling.w01;

import java.util.Arrays;

public class StringKata {

    /**
     * Verifica si una cadena es palíndromo ignorando mayúsculas y espacios,
     * pero exigiendo que la cadena no sea nula.
     */
    public boolean isPalindrome(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input must not be null");
        }
        String normalized = input.replaceAll("\\s+", "").toLowerCase();
        int left = 0;
        int right = normalized.length() - 1;

        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Comprueba si dos cadenas son anagramas (ignorando espacios y mayúsculas).
     */
    public boolean isAnagram(String first, String second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Inputs must not be null");
        }
        char[] a = first.replaceAll("\\s+", "").toLowerCase().toCharArray();
        char[] b = second.replaceAll("\\s+", "").toLowerCase().toCharArray();

        if (a.length != b.length) {
            return false;
        }

        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    /**
     * Cuenta palabras separadas por uno o más espacios en blanco.
     */
    public int countWords(String sentence) {
        if (sentence == null) {
            throw new IllegalArgumentException("Sentence must not be null");
        }
        String trimmed = sentence.trim();
        if (trimmed.isEmpty()) {
            return 0;
        }
        return trimmed.split("\\s+").length;
    }

    /**
     * Aplica un cifrado César desplazando letras 'a'-'z' y 'A'-'Z'.
     * Mantiene intactos números, signos y espacios.
     */
    public String caesarCipher(String text, int shift) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        int normalizedShift = ((shift % 26) + 26) % 26;
        StringBuilder result = new StringBuilder(text.length());

        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if (current >= 'a' && current <= 'z') {
                char shifted = (char) ('a' + (current - 'a' + normalizedShift) % 26);
                result.append(shifted);
            } else if (current >= 'A' && current <= 'Z') {
                char shifted = (char) ('A' + (current - 'A' + normalizedShift) % 26);
                result.append(shifted);
            } else {
                result.append(current);
            }
        }
        return result.toString();
    }

    /**
     * Comprime caracteres repetidos consecutivos (ej. "aabcccccaaa" -> "a2b1c5a3").
     * Si la cadena comprimida no es más corta que la original, devuelve la original.
     */
    public String compress(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input must not be null");
        }
        if (input.length() <= 2) {
            return input;
        }

        StringBuilder compressed = new StringBuilder();
        int count = 1;

        for (int i = 1; i <= input.length(); i++) {
            if (i < input.length() && input.charAt(i) == input.charAt(i - 1)) {
                count++;
            } else {
                compressed.append(input.charAt(i - 1)).append(count);
                count = 1;
            }
        }

        return compressed.length() < input.length() ? compressed.toString() : input;
    }

    /**
     * Cuenta el total de vocales (a, e, i, o, u, mayúsculas o minúsculas).
     */
    public int countVowels(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input must not be null");
        }
        int vowels = 0;
        for (int i = 0; i < input.length(); i++) {
            char c = Character.toLowerCase(input.charAt(i));
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vowels++;
            }
        }
        return vowels;
    }
}