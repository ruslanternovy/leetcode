import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DisjointSetSolverTest {

    private DisjointSetSolver solver;

    @BeforeEach
    void setUp() {
        solver = new DisjointSetSolver();
    }

    @Test
    @DisplayName("Example 1: Basic find and directional union")
    void testExample1() {
        int n = 5;
        int[][] queries = {
                {2, 4},
                {2, 1},
                {1, 3, 1},
                {2, 3}
        };

        List<Integer> expected = List.of(4, 1, 1);
        assertEquals(expected, solver.processQueries(n, queries));
    }

    @Test
    @DisplayName("Example 2: Chained unions preserving y's representative")
    void testExample2() {
        int n = 6;
        int[][] queries = {
                {1, 2, 3},
                {1, 4, 5},
                {2, 2},
                {2, 3},
                {1, 3, 5},
                {2, 2}
        };

        List<Integer> expected = List.of(3, 3, 5);
        assertEquals(expected, solver.processQueries(n, queries));
    }
}