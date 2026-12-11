public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Test 1: Standard reachable case (4 minutes)
        int[][] grid1 = {
            {2, 1, 1},
            {1, 1, 0},
            {0, 1, 1}
        };
        assertEquals(4, solution.orangesRotting(grid1), "Standard reachable");

        // Test 2: Unreachable fresh orange
        int[][] grid2 = {
            {2, 1, 1},
            {0, 1, 1},
            {1, 0, 1}
        };
        assertEquals(-1, solution.orangesRotting(grid2), "Unreachable fresh orange");

        // Test 3: No fresh oranges initially
        int[][] grid3 = {
            {0, 2}
        };
        assertEquals(0, solution.orangesRotting(grid3), "No fresh oranges");

        // Test 4: Multiple initial rotten sources
        int[][] grid4 = {
            {2, 1, 1},
            {1, 1, 1},
            {1, 1, 2}
        };
        assertEquals(2, solution.orangesRotting(grid4), "Multiple rotten sources");

        System.out.println("All Task 2 tests passed!");
    }

    private static void assertEquals(int expected, int actual, String testName) {
        if (expected != actual) {
            throw new AssertionError(testName + ": expected " + expected + ", got " + actual);
        }
        System.out.println("[PASS] " + testName + " -> " + actual);
    }
}
