public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Test 1: Multiple islands
        char[][] grid1 = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };
        assertEquals(3, solution.numIslands(grid1), "Multiple islands");

        // Test 2: All-water grid
        char[][] grid2 = {
            {'0', '0', '0'},
            {'0', '0', '0'}
        };
        assertEquals(0, solution.numIslands(grid2), "All-water grid");

        // Test 3: Single large island
        char[][] grid3 = {
            {'1', '1', '1'},
            {'1', '1', '1'},
            {'1', '1', '1'}
        };
        assertEquals(1, solution.numIslands(grid3), "Single large island");

        // Test 4: Diagonal cells are separate islands
        char[][] grid4 = {
            {'1', '0'},
            {'0', '1'}
        };
        assertEquals(2, solution.numIslands(grid4), "Diagonal cells");

        System.out.println("All Task 1 tests passed!");
    }

    private static void assertEquals(int expected, int actual, String testName) {
        if (expected != actual) {
            throw new AssertionError(testName + ": expected " + expected + ", got " + actual);
        }
        System.out.println("[PASS] " + testName + " -> " + actual);
    }
}
