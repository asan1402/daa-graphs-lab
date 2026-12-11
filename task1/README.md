# Task 1: Number of Islands

## 1. Problem Link and Summary
* **LeetCode:** [200. Number of Islands](https://leetcode.com/problems/number-of-islands/)
* **Summary:** Given an `m × n` 2D grid of `'1'` (land) and `'0'` (water), count the total number of distinct islands. An island is formed by connecting adjacent land cells horizontally or vertically, surrounded by water.

## 2. Graph Model: Vertices and Edges
* **Vertices ($V$):** Each land cell `(r, c)` where `grid[r][c] == '1'` is a vertex. Water cells (`'0'`) are not part of the land graph.
* **Edges ($E$):** An undirected edge exists between two land cells `(r1, c1)` and `(r2, c2)` if and only if they share a side: `|r1 - r2| + |c1 - c2| == 1` (up, down, left, or right).
* **Implicit Graph Representation:** We do not build an explicit adjacency list or edge list. Instead, the 2D array itself encodes all adjacency: from any cell `(r, c)`, its at most 4 neighbors are computed in $O(1)$ time using offset pairs `(-1,0), (1,0), (0,-1), (0,1)`.
* **Why Diagonals Are Not Connected:** The problem defines adjacency strictly as horizontal or vertical (4-directional connectivity). Diagonal neighbors differ in both row and column (`|r1 - r2| == 1` and `|c1 - c2| == 1`), so there is no edge between them and they belong to separate islands unless bridged by horizontal/vertical land cells.

## 3. Chosen Algorithm and Why It Fits
* **Algorithm:** Depth-First Search (DFS) with a `boolean[][] visited` matrix.
* **Why It Fits:** Counting islands is equivalent to counting **connected components** in an undirected graph. Scanning the grid row by row and launching DFS from each unvisited `'1'` visits every cell in that component and marks it in `visited` before returning to the main loop.

## 4. Step-by-Step Worked Trace
Consider a `3 × 4` grid with two islands:

```text
Initial grid:          Traversal order (Island 1 & Island 2):
  c0  c1  c2  c3         c0   c1   c2   c3
r0 1   1   0   0       r0 V1   V2   .    .
r1 1   0   0   1       r1 V3   .    .    V4
r2 0   0   1   1       r2 .    .    V6   V5
```

1. Scan starts at `(0, 0)`: `grid[0][0] == '1'` and `visited[0][0] == false`.
   * Increment `islands = 1`.
   * DFS marks `(0, 0)` (`V1`), moves down to `(1, 0)` (`V3`) or right to `(0, 1)` (`V2`) depending on direction order:
     * With order `up, down, left, right`: `(0,0)` → down `(1,0)` → backtrack → right `(0,1)`.
   * All cells of Island 1 (`(0,0), (1,0), (0,1)`) are now marked `visited = true`.
2. Scan continues through `(0, 2)`, `(0, 3)`, `(1, 0)` (already visited), `(1, 1)`, `(1, 2)` — all skipped.
3. At `(1, 3)`: `grid[1][3] == '1'` and `visited[1][3] == false`.
   * Increment `islands = 2`.
   * DFS marks `(1, 3)` (`V4`) → down `(2, 3)` (`V5`) → left `(2, 2)` (`V6`).
   * All cells of Island 2 are now marked `visited = true`.
4. Remaining cells `(2, 0)..(2, 3)` are either `'0'` or already `visited`.
5. Final answer: **`2`**.

## 5. Correctness Explanation
* **Every island is counted at least once:** The outer nested loops inspect every cell `(r, c)` in the grid. Every island has at least one land cell, so the loop is guaranteed to encounter its first unvisited land cell.
* **Every island is counted at most once:** When the first cell of an island is encountered, DFS explores all reachable land cells in that connected component and sets `visited[r][c] = true`. Any subsequent cell of the same island encountered by the outer loop has `visited[r][c] == true` and will not trigger another increment.
* **No cross-island leakage:** DFS only transitions across 4-directional land neighbors, so water cells (`'0'`) and grid boundaries stop the traversal, ensuring distinct islands remain separate.

## 6. Complexity Analysis
Let $m$ be the number of rows and $n$ be the number of columns.
* **Time Complexity:** $O(m \cdot n)$.
  * The outer loop visits each of the $m \cdot n$ cells once.
  * Each cell is marked `visited[r][c] = true` at most once and checks at most 4 neighbors, so total DFS work across the entire run is $O(m \cdot n)$.
* **Auxiliary Space Complexity:** $O(m \cdot n)$.
  * The `visited` boolean matrix takes $O(m \cdot n)$ space.
  * The recursion call stack in the worst case (a grid filled with `'1'`s forming a single snake-like island) can reach depth $m \cdot n$, also $O(m \cdot n)$.

## 7. Edge Cases and Tests
| Test Case | Grid Description | Expected Output |
| :--- | :--- | :---: |
| Multiple islands | `4 × 5` grid with 3 separate islands | `3` |
| All-water grid | `2 × 3` grid of all `'0'`s | `0` |
| Single large island | `3 × 3` grid of all `'1'`s | `1` |
| Diagonal land cells | `[[1, 0], [0, 1]]` | `2` |

Local test runner: [`Main.java`](./Main.java), LeetCode solution: [`Solution.java`](./Solution.java).

## 8. Evidence and Video Explanation
* **LeetCode Accepted Screenshot:**

  ![LeetCode Accepted - 200. Number of Islands](./accepted.png)

* **Screen-Sharing Video (3–5 min):** [Watch Task 1 Video](https://drive.google.com/file/d/18XkC9gVdyp0McqqVxbn5Epg9O8TQQ_QD/view?usp=sharing)
