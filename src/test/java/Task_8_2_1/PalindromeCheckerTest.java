package Task_8_2_1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PalindromeCheckerTest {
    private PalindromeChecker checker = new PalindromeChecker();

    @Test
    void simpleWord() {
        assertTrue(checker.isPalindrome("radar"));
    }

    @Test
    void sentenceIgnoresSpacesPunctuationAndCase() {
        assertTrue(checker.isPalindrome("A man, a plan, a canal, Panama"));
        assertTrue(checker.isPalindrome("Was it a car or a cat I saw?"));
    }

    @Test
    void notPalindromes() {
        assertFalse(checker.isPalindrome("hello"));
        assertFalse(checker.isPalindrome("openai"));
    }

    @Test
    void specialCases() {
        assertTrue(checker.isPalindrome(""));
        assertTrue(checker.isPalindrome("12321"));
    }
}
