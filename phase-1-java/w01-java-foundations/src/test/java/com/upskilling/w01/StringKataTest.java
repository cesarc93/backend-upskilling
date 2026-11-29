package com.upskilling.w01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StringKataTest {

    private final StringKata kata = new StringKata();

    @Test
    void shouldDetectPalindromesAndNonPalindromes() {
        assertTrue(kata.isPalindrome("radar"));
        assertTrue(kata.isPalindrome("Anita lava la tina"));
        assertTrue(kata.isPalindrome(""));
        assertFalse(kata.isPalindrome("java"));
        assertThrows(IllegalArgumentException.class, () -> kata.isPalindrome(null));
    }

    @Test
    void shouldDetectAnagrams() {
        assertTrue(kata.isAnagram("listen", "silent"));
        assertTrue(kata.isAnagram("Dormitory", "dirty room"));
        assertFalse(kata.isAnagram("hello", "world"));
        assertFalse(kata.isAnagram("abc", "ab"));
        assertThrows(IllegalArgumentException.class, () -> kata.isAnagram(null, "abc"));
        assertThrows(IllegalArgumentException.class, () -> kata.isAnagram("abc", null));
    }

    @Test
    void shouldCountWordsAcrossEdgeCases() {
        assertEquals(0, kata.countWords(""));
        assertEquals(0, kata.countWords("    "));
        assertEquals(1, kata.countWords("Java"));
        assertEquals(4, kata.countWords("   Java   17   String   Kata  "));
        assertThrows(IllegalArgumentException.class, () -> kata.countWords(null));
    }

    @Test
    void shouldApplyCaesarCipherWithPositiveNegativeAndLargeShifts() {
        assertEquals("cde", kata.caesarCipher("abc", 2));
        assertEquals("abc", kata.caesarCipher("xyz", 3));
        assertEquals("bcd", kata.caesarCipher("abc", 27));
        assertEquals("xyz", kata.caesarCipher("abc", -3));
        assertEquals("Khoor, Zruog! 123", kata.caesarCipher("Hello, World! 123", 3));
        assertThrows(IllegalArgumentException.class, () -> kata.caesarCipher(null, 3));
    }

    @Test
    void shouldCompressStringsOrKeepOriginalWhenNotShorter() {
        assertEquals("a2b1c5a3", kata.compress("aabcccccaaa"));
        assertEquals("abc", kata.compress("abc"));
        assertEquals("aabbcc", kata.compress("aabbcc"));
        assertEquals("", kata.compress(""));
        assertThrows(IllegalArgumentException.class, () -> kata.compress(null));
    }

    @Test
    void shouldCountVowelsAndHandleEdgeCases() {
        assertEquals(0, kata.countVowels(""));
        assertEquals(0, kata.countVowels("rhythm myth"));
        assertEquals(5, kata.countVowels("AEIOU"));
        assertEquals(8, kata.countVowels("Programacion en Java"));
        assertThrows(IllegalArgumentException.class, () -> kata.countVowels(null));
    }
}