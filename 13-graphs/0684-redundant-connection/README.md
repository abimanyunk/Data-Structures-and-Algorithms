# 684. Redundant Connection — Medium

[LeetCode problem](https://leetcode.com/problems/redundant-connection/)

## Beginner-friendly problem explanation

A connected graph began as a tree, then gained one extra undirected edge. Remove one edge so it becomes a tree again. If several edges can be removed, return the one appearing last among those in the input.

```text
1 -- 2
 \  /
  3      the third edge closes the cycle
```

## Prerequisite concepts

- A tree is connected and has no cycle.
- A connected component is a group of vertices joined by paths.
- Union-find remembers components through representative parent links.

## Progressive hints

1. What does an extra edge do when a path already exists between its endpoints?
2. Can you search for that path before adding the edge?
3. Could you track just component membership instead of paths?

## Brute-force implementation with detailed comments

Process edges in order. Before adding each one, search the graph built so far for a path between its endpoints. Return the first edge whose endpoints are already connected. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[1,2],[1,3],[2,3]`, first connect 1 to 2. Then connect 1 to 3. At edge `[2,3]`, vertices 2 and 3 already share a component through 1. Return this closing edge.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–6 | Create union-find arrays and look up representatives. The input labels are converted to zero-based indexes. |
| 8–15 | If the representatives match, return that edge. Otherwise merge the two components. |
| 17–28 | Each vertex begins as its own parent with initial rank one. |
| 30–35 | Follow parent links recursively, shortening the path to the root. |
| 37–48 | Find the roots and attach the lower-rank tree to the higher-rank tree. For equal ranks, attach one and raise the other's rank. |
| 49–52 | Close the helper classes and solution. |

## Optimized implementation

Use union-find with component sizes and iterative path compression. Join roots when different. When they match, the incoming edge is redundant and can be returned at once. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

If there are n vertices and n input edges, repeated graph searches can traverse O(n) items per edge for O(n²) time and O(n) graph storage. Union-find with compression and union by size or rank takes amortized O(n·α(n)) time and O(n) space, where α is the very slowly growing inverse Ackermann function.

## Explanation of why the algorithm works

Before the cycle closes, stored components exactly reflect paths from earlier edges. An edge within one component forms a cycle; an edge between components cannot. Because the final graph has exactly one cycle, the first failed union is the last input edge on that cycle. Removing it leaves the connected tree the prompt requests.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[[1,2],[1,3],[2,3]]` | `[2,3]` | Triangle |
| `[[1,2],[2,3],[3,4],[1,4],[1,5]]` | `[1,4]` | Acyclic edge follows the cycle |
| `[[2,3],[1,3],[1,2]]` | `[1,2]` | Input order decides among cycle edges |
| `[[1,4],[3,4],[1,3],[1,2]]` | `[1,3]` | Vertex labels can be processed in any order |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Returning the last edge in the full input can choose an edge outside the cycle.
- Comparing immediate parents instead of roots can misidentify connectivity.
- Joining roots before checking whether they match loses the detection step.

## Interview follow-up questions

- **What if there are several extra edges?** Record every edge whose union fails to get a set of removals that leaves a spanning forest.
- **Directed edges?** Undirected component membership does not detect directed ancestor and indegree conditions.

## Related practice problems

- [Graph Valid Tree](https://leetcode.com/problems/graph-valid-tree/) (Medium) checks the tree property.
- [Number of Provinces](https://leetcode.com/problems/number-of-provinces/) (Medium) also groups undirected components.

## Quick revision notes

- An edge connecting equal roots closes a cycle.
- Find roots before merging, and process in input order.
