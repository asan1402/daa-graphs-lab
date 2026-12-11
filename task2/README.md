# Task 2: Rotting Oranges

## 1. Problem Link and Summary
* **LeetCode:** [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/)
* **Summary:** Given an `m × n` grid where `0` is empty, `1` is a fresh orange, and `2` is a rotten orange, every minute any fresh orange adjacent (4-directionally) to a rotten orange becomes rotten. Return the minimum number of minutes until no fresh oranges remain, or `-1` if some fresh oranges can never rot.

## 2. Graph Model: Vertices and Edges
* **Vertices ($V$):** Grid cells containing oranges (`1` or `2`). Empty cells (`0`) act as barriers and cannot transmit rot.
* **Edges ($E$):** An undirected edge connects two orange cells `(r1, c1)` and `(r2, c2)` if they are orthogonally adjacent (`|r1 - r2| + |c1 - c2| == 1`).
* **Graph Interpretation:** Finding the minimum time for all fresh oranges to rot is equivalent to finding the **maximum shortest-path distance** from the set of all initially rotten oranges (multiple sources) to any fresh orange in an unweighted graph.

## 3. Chosen Algorithm and Why It Fits
* **Algorithm:** Multi-source Breadth-First Search (BFS) processed level by level.
* **Why All Initially Rotten Oranges Must Enter the Queue Before BFS Begins:** All initially rotten oranges start infecting neighbors **simultaneously** at minute `0`. If we ran BFS from one rotten orange at a time, we would serialize parallel waves and overestimate distances for cells closer to a second rotten orange. Enqueuing every `2` before starting ensures level $k$ of the BFS corresponds to all oranges that rot at minute $k$.

## 4. Step-by-Step Worked Trace
Consider the `3 × 3` grid:

```text
Minute 0 (Initial):   Minute 1:             Minute 2:             Minute 3:             Minute 4:
2  1  1               2  2  1               2  2  2               2  2  2               2  2  2
1  1  0               2  1  0               2  2  0               2  2  0               2  2  0
0  1  1               0  1  1               0  1  1               0  2  1               0  2  2
```

* **Before BFS (Minute 0):**
  * `freshCount = 6`
  * Queue / Frontier: `[(0,0)]`
* **Minute 1 (`levelSize = 1`):**
  * Pop `(0,0)`. Infect fresh neighbors `(1,0)` and `(0,1)`. `freshCount = 4`.
  * Queue / Frontier: `[(1,0), (0,1)]`
* **Minute 2 (`levelSize = 2`):**
  * Pop `(1,0)` → infect `(1,1)`.
  * Pop `(0,1)` → infect `(0,2)`.
  * `freshCount = 2`.
  * Queue / Frontier: `[(1,1), (0,2)]`
* **Minute 3 (`levelSize = 2`):**
  * Pop `(1,1)` → infect `(2,1)`.
  * Pop `(0,2)` → no fresh neighbors.
  * `freshCount = 1`.
  * Queue / Frontier: `[(2,1)]`
* **Minute 4 (`levelSize = 1`):**
  * Pop `(2,1)` → infect `(2,2)`.
  * `freshCount = 0`.
  * Loop terminates because `freshCount == 0`.
* **Result:** `4` minutes.

## 5. Correctness Explanation
* **Why BFS Yields Minimum Time:** In an unweighted graph, BFS explores vertices in strictly non-decreasing order of distance from the initial source set. Every cell reached at level $t$ has shortest distance $t$ from the nearest initially rotten orange, and no shorter path exists.
* **Termination and Unreachable Oranges:** Each fresh orange is marked `2` as soon as it is enqueued, so it is processed at most once. If `freshCount > 0` when the queue becomes empty, those remaining fresh oranges lie in disconnected components without any rotten source, so returning `-1` is exact.

## 6. Complexity Analysis
Let $m$ be the number of rows and $n$ be the number of columns.
* **Time Complexity:** $O(m \cdot n)$.
  * Initial scan checks all $m \cdot n$ cells once.
  * Each cell enters and leaves the queue at most once, checking at most 4 neighbors in $O(1)$ time.
* **Auxiliary Space Complexity:** $O(m \cdot n)$.
  * In the worst case, the BFS queue can hold up to $O(m \cdot n)$ cells (e.g., if almost all cells are initially rotten or form a wide frontier).

## 7. Edge Cases and Tests
| Test Case | Grid Description | Expected Output |
| :--- | :--- | :---: |
| Standard reachable | `3 × 3` grid with 1 rotten orange | `4` |
| Unreachable fresh orange | Bottom-left fresh orange isolated by `0`s | `-1` |
| No fresh oranges | `[[0, 2]]` (`freshCount == 0`) | `0` |
| Multiple rotten sources | Two `2`s in opposite corners of `3 × 3` all-orange grid | `2` |

Local test runner: [`Main.java`](./Main.java), LeetCode solution: [`Solution.java`](./Solution.java).

## 8. Evidence and Video Explanation
* **LeetCode Accepted Screenshot:**

  ![LeetCode Accepted - 994. Rotting Oranges](./accepted.png)

* **Screen-Sharing Video (3–5 min):** [Watch Task 2 Video](https://drive.google.com/file/d/1Uk7nJ9ony-WjsH8VIAL2rl9Mku7wBViJ/view?usp=sharing)
