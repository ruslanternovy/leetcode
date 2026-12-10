public class LongestStringWithoutRepeatingCharactersTest {
    private static void check(Solution solution, String input, int expected) {
        int actual = solution.lengthOfLongestSubstring(input);

        if (actual != expected) {
            throw new AssertionError(
                    "Input: \"" + input + "\"; expected: " + expected
                            + ", actual: " + actual
            );
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution, "", 0);
        check(solution, " ", 1);
        check(solution, "abcabcbb", 3);
        check(solution, "bbbbb", 1);
        check(solution, "pwwkew", 3);
        check(solution, "abba", 2);
        check(solution, "dvdf", 3);
        check(solution, "tmmzuxt", 5);
        check(solution, "a b a", 3);
        check(solution, "aAbB1!", 6);

        System.out.println("All tests passed.");
    }
}
