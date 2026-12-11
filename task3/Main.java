public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Test 1: Acyclic schedule (possible)
        int[][] prereqs1 = {{1, 0}, {2, 0}, {3, 1}, {3, 2}};
        assertEquals(true, solution.canFinish(4, prereqs1), "Acyclic DAG schedule");

        // Test 2: Cyclic schedule (impossible)
        int[][] prereqs2 = {{1, 0}, {0, 1}};
        assertEquals(false, solution.canFinish(2, prereqs2), "Direct 2-cycle");

        // Test 3: Cycle with independent course
        int[][] prereqs3 = {{1, 0}, {2, 1}, {0, 2}};
        assertEquals(false, solution.canFinish(4, prereqs3), "3-cycle with isolated course 3");

        // Test 4: No prerequisites
        int[][] prereqs4 = {};
        assertEquals(true, solution.canFinish(3, prereqs4), "No prerequisites");

        System.out.println("All Task 3 tests passed!");
    }

    private static void assertEquals(boolean expected, boolean actual, String testName) {
        if (expected != actual) {
            throw new AssertionError(testName + ": expected " + expected + ", got " + actual);
        }
        System.out.println("[PASS] " + testName + " -> " + actual);
    }
}
