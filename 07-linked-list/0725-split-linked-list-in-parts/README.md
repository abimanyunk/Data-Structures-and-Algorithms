# 725. Split Linked List in Parts — Medium

[LeetCode problem](https://leetcode.com/problems/split-linked-list-in-parts/)

## Beginner-friendly problem explanation

Split a linked list into exactly k consecutive parts. Keep the original order and make the lengths differ by at most one. If some parts are longer, they must come first. When there are too few nodes, the last parts are empty.

```text
1 -> 2 -> 3 -> 4 -> 5, k=3
[1 -> 2] | [3 -> 4] | [5]
sizes: 2, 2, 1
```

## Prerequisite concepts

- Integer division gives the smallest intended part size.
- The remainder tells how many of the first parts need one extra node.
- A portion ends by pointing its last node to null.

## Progressive hints

1. How many nodes does each part get if the length divides evenly by k?
2. Where do the leftovers go?
3. Which reference must you save before cutting a link?

## Brute-force implementation with detailed comments

Collect all node references in an array list. Use the length formula to choose each part's start and end, then cut the stored end node's link. This is easy to index but saves every node reference. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For n=5 and k=3, the base size is 1 and two parts receive an extra node. Cut after nodes 2 and 4, then after the final node. The heads are 1, 3, and 5.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–13 | Document the judge's node type and declare the split method. |
| 14–22 | Allocate k results and count all nodes. |
| 24–30 | Divide the length by k and store the remaining number of longer parts. |
| 31–41 | For each part, save its head and give one extra node while the remainder is positive. |
| 43–55 | Advance by the chosen size, cut after the last visited node, and save the part head. |
| 56–60 | Finish all k parts and return them. |

## Optimized implementation

Count once to get the required lengths. Traverse again without saving a node array. For each nonempty part, walk to its last node, save the following head, and clear the last link. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

Both methods visit O(n+k) items for n nodes and k parts. The indexed baseline uses O(n) auxiliary references plus the O(k) result. The direct cut uses O(1) working references beyond that result array.

## Explanation of why the algorithm works

Write n as `q*k+r`. Giving q nodes to every part and one more to the first r uses exactly n nodes, respects the allowed difference, and keeps larger parts first. The traversal consumes the positions consecutively, and cutting each boundary ensures separate chains.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,2,3]`, `5` | `[[1],[2],[3],[],[]]` | Short list needs empty tail parts |
| `[1,2,3,4,5,6,7,8,9,10]`, `3` | `[[1,2,3,4],[5,6,7],[8,9,10]]` | Give the extra node to the first part |
| `[]`, `3` | `[[],[],[]]` | Empty input still yields k parts |
| `[4,5]`, `1` | `[[4,5]]` | Keep the whole list in one part |
| `[1,2,3,4]`, `2` | `[[1,2],[3,4]]` | Equal sizes |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Giving all leftovers to one part can violate the maximum length difference.
- Cutting before saving the next head loses the remainder.
- Returning fewer than k entries drops the required empty parts.

## Interview follow-up questions

- **Split a stream whose length is unknown?** To guarantee balanced final sizes, first know the length or buffer enough data to revise boundaries.
- **Keep the input intact?** Copy the nodes into separate output lists instead of cutting links.

## Related practice problems

- [Rotate List](https://leetcode.com/problems/rotate-list/) (Medium) counts nodes and cuts at a computed boundary.
- [Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) (Medium) also finds a cut point by position.

## Quick revision notes

- First n%k parts get one more than n/k.
- Save the next head before breaking the tail link.
