import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RemoveElementFromArrayTest {

    private RemoveElementFromArray solution;

    @BeforeEach
    void setUp() {
        solution = new RemoveElementFromArray();
    }

    @Test
    @DisplayName("Removes multiple occurrences scattered in the array")
    void testRemovesMultipleOccurrences() {
        int[] nums = {0, 1, 2, 2, 3, 0, 4, 2};
        int val = 2;

        int k = solution.removeElement(nums, val);

        assertEquals(5, k);
        assertArrayEquals(new int[]{0, 1, 3, 0, 4}, Arrays.copyOf(nums, k));
    }

    @Test
    @DisplayName("Removes elements at the beginning and end of the array")
    void testRemovesAtBoundaries() {
        int[] nums = {3, 2, 2, 3};
        int val = 3;

        int k = solution.removeElement(nums, val);

        assertEquals(2, k);
        assertArrayEquals(new int[]{2, 2}, Arrays.copyOf(nums, k));
    }

    @Test
    @DisplayName("Handles array where all elements match target value")
    void testAllElementsMatch() {
        int[] nums = {5, 5, 5, 5};
        int val = 5;

        int k = solution.removeElement(nums, val);

        assertEquals(0, k);
        assertArrayEquals(new int[]{}, Arrays.copyOf(nums, k));
    }

    @Test
    @DisplayName("Handles array where no elements match target value")
    void testNoElementsMatch() {
        int[] nums = {1, 2, 3, 4};
        int val = 9;

        int k = solution.removeElement(nums, val);

        assertEquals(4, k);
        assertArrayEquals(new int[]{1, 2, 3, 4}, Arrays.copyOf(nums, k));
    }

    @Test
    @DisplayName("Handles an empty array gracefully")
    void testEmptyArray() {
        int[] nums = {};
        int val = 1;

        int k = solution.removeElement(nums, val);

        assertEquals(0, k);
        assertArrayEquals(new int[]{}, Arrays.copyOf(nums, k));
    }

    @Test
    @DisplayName("Handles single-element array when target matches")
    void testSingleElementMatch() {
        int[] nums = {7};
        int val = 7;

        int k = solution.removeElement(nums, val);

        assertEquals(0, k);
    }

    @Test
    @DisplayName("Handles single-element array when target does not match")
    void testSingleElementNoMatch() {
        int[] nums = {7};
        int val = 3;

        int k = solution.removeElement(nums, val);

        assertEquals(1, k);
        assertArrayEquals(new int[]{7}, Arrays.copyOf(nums, k));
    }
}

