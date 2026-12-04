# 773. Sliding Puzzle — Hard

[LeetCode problem](https://leetcode.com/problems/sliding-puzzle/)

## Beginner-friendly problem explanation

On a 2×3 board, 0 represents the empty spot. Swap it with one neighbor sharing an edge. Find the fewest swaps to reach the arrangement `1,2,3 / 4,5,0`. If the starting arrangement cannot reach it, return −1.

```text
1 2 3      1 2 3
4 _ 5  ->  4 5 _   one legal move
```

## Prerequisite concepts

- A state is one complete placement of the six tiles.
- A legal move connects two states with equal cost, one move.
- Breadth-first search checks all states at distance d before states at distance d+1.

## Progressive hints

1. How can you encode a board as six characters?
2. What positions may the zero move to?
3. What would happen if BFS started at the target instead of the input?

## Brute-force implementation with detailed comments

Run breadth-first search forward from the input. Generate each adjacent zero swap and add new states to a queue. This is the same minimum-distance search as the original. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `123405`, the zero is at index 4 and may exchange with indexes 1, 3, or 5. Swapping with 5 makes `123450`, which is reached after one queue layer. The starting board itself would count as zero moves.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–8 | Define the swap neighbors of all six positions, the goal string, and search collections. |
| 10–19 | Flatten the board, enqueue the start, mark it visited, and set the distance to zero. |
| 21–31 | Process states one level at a time, checking for the goal and locating the zero. |
| 33–43 | Build each neighbor by swapping zero with a permitted position. Enqueue it only on its first visit. |
| 44–50 | Advance the distance after a full layer, or return −1 if there are no states left. |

## Optimized implementation

Precompute distances from the goal once and reuse them for every starting board. The moves are reversible, so the shortest distance from the goal to a board equals the distance in the requested direction. For one query the original may visit fewer states; repeated queries benefit from sharing the table. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

With S reachable states and at most four neighbors per state, one search takes O(S) time and O(S) space for fixed-size boards. For this grid, S is bounded by 6!, and each state string has length six. Precomputing costs the same search bound once, then each query needs only encoding and an expected constant-time lookup.

## Explanation of why the algorithm works

The puzzle graph has an undirected edge for every legal swap, because every swap can be undone. BFS finds the fewest edges to each reachable state by exploring equal-length paths in order. From the target, it records exactly the distances to all states in its component. A missing input cannot reach the target.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[[1,2,3],[4,0,5]]` | `1` | One swap solves the board |
| `[[1,2,3],[5,4,0]]` | `-1` | Unreachable tile arrangement |
| `[[4,1,2],[5,0,3]]` | `5` | Several moves |
| `[[1,2,3],[4,5,0]]` | `0` | Already solved |
| `[[3,2,4],[1,5,0]]` | `14` | Known deeper reachable state |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Allowing horizontal moves across the end of a row produces illegal states.
- Using DFS and returning its first solution need not give the fewest moves.
- Re-enqueueing visited states wastes time and can cause endless cycles.

## Interview follow-up questions

- **Return the moves?** Keep a predecessor or a next step for each state and reconstruct the path.
- **Larger board?** The number of states grows factorially, so consider a heuristic search such as A*.

## Related practice problems

- [Open the Lock](https://leetcode.com/problems/open-the-lock/) (Medium) also searches a state graph with BFS.
- [Minimum Genetic Mutation](https://leetcode.com/problems/minimum-genetic-mutation/) (Medium) models legal changes as edges.

## Quick revision notes

- Encode the board and swap zero only with adjacent positions.
- Equal-cost moves make BFS exact.
