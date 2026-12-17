import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class Recusion1Test {

    private Recursion1 recursion;

    @BeforeEach
    void setUp() {
        recursion = new Recursion1();
    }

    @Test
    void reverseString_nullArray_returnsSafely() {
        assertDoesNotThrow(() -> recursion.reverseString(null));
    }

    @Test
    void reverseString_emptyArray_remainsEmpty() {
        char[] input = {};
        recursion.reverseString(input);
        assertArrayEquals(new char[]{}, input);
    }

    @Test
    void reverseString_singleCharacter_remainsUnchanged() {
        char[] input = {'z'};
        recursion.reverseString(input);
        assertArrayEquals(new char[]{'z'}, input);
    }

    @Test
    void reverseString_evenLengthArray_reversesAllElements() {
        char[] input = {'h', 'e', 'l', 'o'};
        recursion.reverseString(input);
        assertArrayEquals(new char[]{'o', 'l', 'e', 'h'}, input);
    }

    @Test
    void reverseString_oddLengthArray_keepsCenterElementInPlace() {
        char[] input = {'a', 'b', 'c', 'd', 'e'};
        recursion.reverseString(input);
        assertArrayEquals(new char[]{'e', 'd', 'c', 'b', 'a'}, input);
    }

    @Test
    void reverseString_palindromeAndDuplicates_preservesSequence() {
        char[] palindrome = {'r', 'a', 'c', 'e', 'c', 'a', 'r'};
        recursion.reverseString(palindrome);
        assertArrayEquals(new char[]{'r', 'a', 'c', 'e', 'c', 'a', 'r'}, palindrome);

        char[] duplicates = {'x', 'x', 'x'};
        recursion.reverseString(duplicates);
        assertArrayEquals(new char[]{'x', 'x', 'x'}, duplicates);
    }

    @Test
    void helper_equalOrInvertedBounds_doesNotSwap() {
        char[] input = {'1', '2', '3', '4'};

        recursion.helper(2, 2, input);
        assertArrayEquals(new char[]{'1', '2', '3', '4'}, input);

        recursion.helper(3, 1, input);
        assertArrayEquals(new char[]{'1', '2', '3', '4'}, input);
    }
}