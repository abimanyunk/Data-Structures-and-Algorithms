# 61. Rotate List — Medium

[LeetCode problem](https://leetcode.com/problems/rotate-list/)

## Beginner-friendly problem explanation

Rotate a linked list to the right by k places. One move takes the last node and puts it at the front. Two moves on `[1,2,3,4,5]` move the final two nodes as a group, keeping 4 before 5. Return the new head.

```text
before: 1 -> 2 -> 3 | 4 -> 5 -> null
                        suffix
 after: 4 -> 5 -> 1 -> 2 -> 3 -> null
```

## Prerequisite concepts

- A node has a `next` reference; reaching the last item requires following links.
- Rotating n times restores a list of length n. `k % n` is the remaining shift.
- A temporary circular list must be broken before returning.

## Progressive hints

1. What work would one tail-to-front move take?
2. Can you reduce a huge k before doing any moves?
3. If the last r nodes move to the front, which node should become the new tail?

## Brute-force implementation with detailed comments

Count the nodes and reduce the move count. For each remaining move, walk to the node just before the tail, detach the tail, and attach it before the old head. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `n=5` and `k=2`, keep a shift of 2. The new tail is the third node, value 3. Save node 4, link old tail 5 to old head 1, and clear `3.next`. The saved node 4 now starts the list.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–20 | Repeated comments show the judge's linked-list type. |
| 21–25 | Handle an empty list, one node, or zero moves. |
| 27–33 | Count the nodes while moving a reference to the old tail. |
| 35–39 | Reduce the shift and return early if only full turns remain. |
| 41–49 | Connect the old tail to the head and find the new tail, the `(n-k)`th node. |
| 51–57 | Save the next node as new head, break the cycle, and return it. |

## Optimized implementation

Find the old tail and length, locate the new tail while the list is still linear, then exchange the two boundary links. This uses the same split as the original. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For n nodes and r = k % n, the baseline makes r walks of up to n steps after counting, taking O(n(r+1)) time. Both direct versions count and walk to the split in O(n) total time. Each version uses O(1) auxiliary space.

## Explanation of why the algorithm works

Every full turn leaves all positions unchanged. After the remaining r turns, the suffix of r nodes must precede the prefix of n−r nodes. Cutting between those groups and appending the old prefix after the suffix changes just their order, not their internal links.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,2,3,4,5]`, `2` | `[4,5,1,2,3]` | Suffix moves ahead without reversing |
| `[0,1,2]`, `4` | `[2,0,1]` | Four shifts reduce to one |
| `[]`, `3` | `[]` | Empty input |
| `[7]`, `2000000000` | `[7]` | One node and a large shift |
| `[1,2,3]`, `6` | `[1,2,3]` | Full turns leave the order unchanged |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Computing the remainder before checking for an empty list divides by zero.
- Using `n-r` as a zero-based index cuts one node late.
- Leaving the new tail linked creates a cycle.

## Interview follow-up questions

- **Left rotation?** For a nonzero left shift r, rotate right by n−r.
- **Why reduce k?** The exact same layout repeats every n operations.

## Related practice problems

- [Rotate Array](https://leetcode.com/problems/rotate-array/) (Medium) uses the same cyclic shift on indexed values.
- [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) (Easy) practices rewiring links.

## Quick revision notes

- Reduce k modulo the list length.
- The `(n-r)`th real node becomes the tail.
