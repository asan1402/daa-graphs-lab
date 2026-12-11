public class Solution {
    private static final int[][] DIRECTIONS = {
        {-1, 0}, // up
        {1, 0},  // down
        {0, -1}, // left
        {0, 1}   // right
    };

    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int islands = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1' && !visited[r][c]) {
                    islands++;
                    dfs(grid, visited, r, c);
                }
            }
        }

        return islands;
    }

    private void dfs(char[][] grid, boolean[][] visited, int row, int col) {
        int rows = grid.length;
        int cols = grid[0].length;

        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            return;
        }
        if (grid[row][col] != '1' || visited[row][col]) {
            return;
        }

        visited[row][col] = true;

        for (int[] dir : DIRECTIONS) {
            dfs(grid, visited, row + dir[0], col + dir[1]);
        }
    }
}
