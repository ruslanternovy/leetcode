import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RecursionTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    void setUpStreams() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void printReverse_standardWord_printsReversed() {
        Recursion.printReverse("hello".toCharArray());
        assertEquals("olleh", outContent.toString());
    }

    @Test
    void printReverse_singleCharacter_printsSameCharacter() {
        Recursion.printReverse(new char[]{'a'});
        assertEquals("a", outContent.toString());
    }

    @Test
    void printReverse_emptyArray_printsNothing() {
        Recursion.printReverse(new char[]{});
        assertEquals("", outContent.toString());
    }

    @Test
    void printReverse_nullArray_printsNothing() {
        Recursion.printReverse(null);
        assertEquals("", outContent.toString());
    }

    @Test
    void printReverse_palindromicInput_printsSameSequence() {
        Recursion.printReverse("racecar".toCharArray());
        assertEquals("racecar", outContent.toString());
    }

    @Test
    void printReverse_spacesAndSymbols_preservesAllCharacters() {
        Recursion.printReverse("a b!1".toCharArray());
        assertEquals("1!b a", outContent.toString());
    }
}