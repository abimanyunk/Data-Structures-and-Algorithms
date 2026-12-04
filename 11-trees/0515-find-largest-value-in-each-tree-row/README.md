# 515. Find Largest Value in Each Tree Row — Medium

[LeetCode problem](https://leetcode.com/problems/find-largest-value-in-each-tree-row/)

## Beginner-friendly problem explanation

Return one number per depth of a binary tree: the largest value on that row. The root is the only node in row zero. Rows may have missing children, repeated values, or negative values.

```text
         1          row 0 -> 1
       /   \
      3     2       row 1 -> 3
     / \     \
    5   3     9     row 2 -> 9
```

## Prerequisite concepts

- The depth of a child is its parent's depth plus one.
- A queue removes nodes in the order they were added.
- Breadth-first search processes all nodes at a depth before the next depth.

## Progressive hints

1. How could you find a given row's maximum by revisiting the tree?
2. Can you organize visits so all nodes of a depth arrive together?
3. How can the queue size tell you where one row ends?

## Brute-force implementation with detailed comments

Calculate the tree height, then walk from the root for each depth, stopping when you reach the requested row. This measures one row at a time but repeatedly traverses its ancestors. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For the illustrated tree, the queue starts with `[1]`. Remove one node and record 1, enqueueing 3 and 2. The next row starts with two nodes, whose maximum is 3. They enqueue 5, 3, and 9, whose maximum is 9.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–31 | Document the node class twice, then declare the solution. |
| 32–40 | Use a fixed-size depth array, handle an empty root, fill with the least int, and traverse from depth zero. |
| 42–48 | Append the stored maximum for each visited depth and return the list. |
| 51–55 | Stop at null and traverse each child's subtree at the next depth. |
| 58–65 | Update the current row maximum and deepest row index. The original's max-depth field assumes a fresh solution instance. |

## Optimized implementation

Use a breadth-first queue. At the start of a row, save how many nodes are currently queued. Remove exactly that many nodes, collect their maximum, and leave their children for the next round. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For n nodes and h rows, the baseline does at most O(nh) work and uses O(h) recursion stack space. Breadth-first search takes O(n) time and O(w) queue space for maximum row width w. The original traverses n nodes but initializes a fixed-capacity row array of size L=10,000, so its time is O(n+L) and working storage is O(h+L).

## Explanation of why the algorithm works

At each outer-loop start, the queue contains exactly the nodes for the current row. During processing, children are added after those nodes. Removing only the saved row size visits every current node once and no child yet. The resulting maximum is therefore correct, and the queue is ready for the next row.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,3,2,5,3,null,9]` | `[1,3,9]` | Compare several nodes on each row |
| `[]` | `[]` | Empty tree |
| `[-5,-2,-7]` | `[-5,-2]` | Negative levels cannot start with zero as their maximum |
| `[-2147483648]` | `[-2147483648]` | Smallest signed integer |
| `[1,null,2,null,3]` | `[1,2,3]` | Skewed tree |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Starting a maximum at zero fails for negative rows.
- Re-reading the growing queue size inside the loop mixes rows.
- Returning one maximum for the entire tree doesn't answer each depth.

## Interview follow-up questions

- **What if only the bottom row matters?** Record the latest row's maximum and discard earlier row outputs.
- **Which is better on a very wide tree?** A depth-first scan can use less temporary memory than a wide queue if its recursion depth is small.

## Related practice problems

- [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) (Medium) returns whole rows.
- [Average of Levels in Binary Tree](https://leetcode.com/problems/average-of-levels-in-binary-tree/) (Easy) computes a different row statistic.

## Quick revision notes

- Snapshot the queue size at the start of each row.
- Initialize a candidate maximum to Integer.MIN_VALUE.
