package Task_8_1_2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringManipulatorTest {
    private StringManipulator sm;

    @BeforeEach
    void setUp() {
        sm = new StringManipulator();
    }

    @Test
    void concatenate() {
        assertEquals("HelloWorld", sm.concatenate("Hello", "World"));
        assertEquals("Hello", sm.concatenate("Hello", ""));
    }

    @Test
    void findLength() {
        assertEquals(5, sm.findLength("Hello"));
        assertEquals(0, sm.findLength(""));
    }

    @Test
    void convertToUpperCase() {
        assertEquals("HELLO", sm.convertToUpperCase("Hello"));
    }

    @Test
    void convertToLowerCase() {
        assertEquals("hello", sm.convertToLowerCase("HeLLo"));
    }

    @Test
    void containsSubstring() {
        assertTrue(sm.containsSubstring("Hello World", "World"));
        assertFalse(sm.containsSubstring("Hello", "bye"));
    }
}