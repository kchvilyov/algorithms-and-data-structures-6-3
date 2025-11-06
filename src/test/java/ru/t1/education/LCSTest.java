package ru.t1.education;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LCSTest {

    @Test
    void testEmptyStrings() {
        assertEquals("", LCS.findLCS("", ""));
        assertEquals("", LCS.findLCS("abc", ""));
        assertEquals("", LCS.findLCS("", "def"));
    }

    @Test
    void testNoCommonSubsequence() {
        assertEquals("", LCS.findLCS("abc", "def"));
    }

    @Test
    void testFullMatch() {
        assertEquals("abc", LCS.findLCS("abc", "abc"));
    }

    @Test
    void testPartialMatch() {
        assertEquals("ADH", LCS.findLCS("ABCDGH", "AEDFHR"));
        assertEquals("GTAB", LCS.findLCS("AGGTAB", "GXTXAYB"));
    }

    @Test
    void testCaseSensitivity() {
        assertEquals("bc", LCS.findLCS("Abc", "abc")); // 'A' != 'a'
    }

    @Test
    void testSingleCharacter() {
        assertEquals("a", LCS.findLCS("a", "a"));
        assertEquals("", LCS.findLCS("a", "b"));
    }

    @Test
    void testRepeatedCharacters() {
        assertEquals("aa", LCS.findLCS("aaaa", "aa"));
        assertEquals("ab", LCS.findLCS("abab", "ab"));
    }

    @Test
    void testNullInput() {
        assertEquals("", LCS.findLCS(null, "test"));
        assertEquals("", LCS.findLCS("test", null));
        assertEquals("", LCS.findLCS(null, null));
    }
}