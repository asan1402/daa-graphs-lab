# Task 3: Course Schedule

## 1. Problem Link and Summary
* **LeetCode:** [207. Course Schedule](https://leetcode.com/problems/course-schedule/)
* **Summary:** Given `numCourses` labeled `0` to `numCourses - 1` and a list of prerequisite pairs `[a, b]` (meaning you must take course `b` before course `a`), determine whether it is possible to finish all courses.

## 2. Graph Model: Vertices and Edges
* **Vertices ($V$):** Each course `0 .. numCourses - 1` is a vertex.
* **Edges ($E$):** Each prerequisite pair `[a, b]` represents a **directed edge `b → a`** (from prerequisite `b` to dependent course `a`).
* **Why a Directed Cycle Makes Completion Impossible:** Suppose there is a directed cycle $c_1 \to c_2 \to \dots \to c_k \to c_1$. Completing $c_1$ requires completing $c_k$ first, which requires $c_{k-1}$, ..., which requires $c_1$. Since no course in the cycle can be taken before itself, none of the courses in the cycle can ever be started.

## 3. Chosen Algorithm and Why It Fits
* **Algorithm:** Kahn's Algorithm (BFS Topological Sort using in-degrees).
* **Why It Fits:** A schedule exists if and only if the directed prerequisite graph is a **Directed Acyclic Graph (DAG)**, i.e., admits a topological ordering of all $V$ vertices. Kahn's algorithm iteratively removes vertices with `inDegree == 0` (courses whose prerequisites are all satisfied). If a cycle exists, vertices in or reachable only from the cycle will never reach `inDegree == 0`.

## 4. Step-by-Step Worked Trace

### Example A: Possible Schedule (Acyclic)
`numCourses = 4`, `prerequisites = [[1, 0], [2, 0], [3, 1], [3, 2]]`

```text
0 ──▶ 1 ──▶ 3
│           ▲
└───▶ 2 ────┘
```

* **Initial `inDegree`:** `[0: 0, 1: 1, 2: 1, 3: 2]`
* **Initial Queue:** `[0]`, `completed = 0`
* **Step 1:** Pop `0`, `completed = 1`. Decrement `inDegree[1]` → `0`, `inDegree[2]` → `0`. Queue: `[1, 2]`.
* **Step 2:** Pop `1`, `completed = 2`. Decrement `inDegree[3]` → `1`. Queue: `[2]`.
* **Step 3:** Pop `2`, `completed = 3`. Decrement `inDegree[3]` → `0`. Queue: `[3]`.
* **Step 4:** Pop `3`, `completed = 4`. Queue: `[]`.
* **Result:** `completed == 4 == numCourses` → **`true`**.

### Example B: Impossible Schedule (Cyclic)
`numCourses = 3`, `prerequisites = [[1, 0], [2, 1], [1, 2]]`

```text
0 ──▶ 1 ⇄ 2
```

* **Initial `inDegree`:** `[0: 0, 1: 2, 2: 1]`
* **Initial Queue:** `[0]`, `completed = 0`
* **Step 1:** Pop `0`, `completed = 1`. Decrement `inDegree[1]` → `1`. Queue: `[]`.
* **Loop terminates:** Queue is empty, while `inDegree[1] == 1` and `inDegree[2] == 1` (neither reached `0` because of the cycle `1 ⇄ 2`).
* **Result:** `completed == 1 != 3` → **`false`** (cycle detected).

## 5. Correctness Explanation
* **Soundness:** Every time a vertex is popped from the queue, its `inDegree` is `0`, meaning all of its prerequisites have already been processed. Thus, the sequence of popped vertices forms a valid course-taking order.
* **Completeness:**
  * If the graph has **no cycles** (is a DAG), every non-empty subgraph has at least one vertex with in-degree 0, so the algorithm processes all $V$ vertices (`completed == numCourses`).
  * If the graph **has a cycle**, no vertex in that cycle can ever have its `inDegree` reduced to `0` (each has at least one incoming edge from another vertex in the cycle that hasn't been processed). Therefore, `completed < numCourses`, and the algorithm returns `false`.

## 6. Complexity Analysis
Let $V$ be `numCourses` and $E$ be `prerequisites.length`.
* **Time Complexity:** $O(V + E)$.
  * Building the adjacency list and `inDegree` array takes $O(V + E)$.
  * Each vertex is enqueued and dequeued at most once ($O(V)$), and each directed edge is inspected once when its source vertex is popped ($O(E)$).
* **Auxiliary Space Complexity:** $O(V + E)$.
  * Adjacency list stores $V$ lists and $E$ edges: $O(V + E)$.
  * `inDegree` array and BFS queue each take $O(V)$ space.

## 7. Edge Cases and Tests
| Test Case | Description | Expected Output |
| :--- | :--- | :---: |
| Acyclic DAG | 4 courses forming a diamond `0→1→3`, `0→2→3` | `true` |
| Direct 2-cycle | `[[1, 0], [0, 1]]` (`0 ⇄ 1`) | `false` |
| Cycle + isolated course | 4 courses, `0→1→2→0` cycle, course `3` isolated | `false` |
| No prerequisites | 3 courses, `[]` | `true` |

Local test runner: [`Main.java`](./Main.java), LeetCode solution: [`Solution.java`](./Solution.java).

## 8. Evidence and Video Explanation
* **LeetCode Accepted Screenshot:**

  ![LeetCode Accepted - 207. Course Schedule](./accepted.png)

* **Screen-Sharing Video (3–5 min):** [Watch Task 3 Video](https://drive.google.com/file/d/1Ln2DqNZtcrbuzF-yn51XVoBcBXu4jLqp/view?usp=sharing)
