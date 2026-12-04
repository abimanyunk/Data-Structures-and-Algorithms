# 83. Remove Duplicates from Sorted List — Easy

[LeetCode problem](https://leetcode.com/problems/remove-duplicates-from-sorted-list/)

## Beginner-friendly problem explanation

The linked list is sorted, so equal values appear next to each other. Keep one node from each group. On `1 → 1 → 2`, change the first 1's link so it skips the next 1 and points to 2.

```text
before: [1] -> [1] -> [2] -> [3] -> [3] -> null
         keep   skip   keep   keep   skip
 after: [1] --------> [2] -> [3] --------> null
```

## Prerequisite concepts

- A node's `next` field points to the next node, or is `null` at the tail.
- To bypass a successor, assign `node.next = node.next.next`.
- Retaining one copy of a group differs from deleting a group entirely.

## Progressive hints

1. Do you have to search far away for a duplicate?
2. What link needs changing when two adjacent nodes match?
3. After a bypass, can this same node have another equal successor?

## Brute-force implementation with detailed comments

Traverse the input and copy the first value from each run into a new chain. This separates reading and writing to make the grouping logic visible. The optimized method removes duplicate nodes directly in the provided list. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

In `[1,1,2,3,3]`, compare the first two 1s and bypass the second. Compare 1 with 2 and advance. Compare 2 with 3 and advance again. The next 3 matches, so bypass it, leaving the first 3 linked to null.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–11 | Describe the judge's node type and declare the solution. |
| 12–17 | Start at the head, handle zero or one node, and place `end` at the next node. |
| 18–21 | When the two values match, advance `end` to look beyond the repeated value. |
| 22–27 | When they differ, connect the last kept node to the next distinct node and advance both references. |
| 28–31 | Break any link to leftover duplicates at the end and return the original head. |

## Optimized implementation

Keep one current node. Bypass its successor when their values match; otherwise, move forward. Recheck the same current node after a bypass. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

Each variant reads or bypasses at most n nodes, giving O(n) time. The original and optimized variants use O(1) auxiliary space. The baseline builds up to n new output nodes, with O(1) working space beyond that output.

## Explanation of why the algorithm works

Since the list is sorted, all copies of the current value are adjacent. Removing an equal successor leaves one copy and preserves sorted order. Once a different successor appears, no later node can duplicate the current value, so it is safe to advance.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,1,2]` | `[1,2]` | Duplicate at the head |
| `[1,1,2,3,3]` | `[1,2,3]` | Duplicate at the tail |
| `[5,5,5]` | `[5]` | All values equal |
| `[]` | `[]` | Empty list |
| `[-3,0,1]` | `[-3,0,1]` | Distinct values remain |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Advancing immediately after bypassing skips part of a long equal run.
- Reading `node.next.val` without checking for a successor fails at the tail.
- Removing every node from a repeated group solves a different problem.

## Interview follow-up questions

- **What if the list is unsorted?** Use a set to remember values if order matters.
- **Remove all repeated values?** Identify full runs and keep only runs of length one.

## Related practice problems

- [Remove Duplicates from Sorted List II](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/) (Medium) removes every copy of duplicates.
- [Remove Linked List Elements](https://leetcode.com/problems/remove-linked-list-elements/) (Easy) practices bypassing nodes.

## Quick revision notes

- Keep the first node of each sorted run.
- Stay at the current node until its next value differs.
