# 23. Merge k Sorted Lists — Hard

[LeetCode problem](https://leetcode.com/problems/merge-k-sorted-lists/) · Linked lists · Heap · Pairwise merge

## Beginner-friendly problem explanation

You have several chains of numbers. Each chain is already in order from smallest to largest. Build one sorted chain containing every number, including duplicates. Some chains may be empty. If there are no numbers, return `null`.

```text
A: [1] -> [4] -> [5]
B: [1] -> [3] -> [4]
C: [2] -> [6]
    ^       The front of each chain is its smallest remaining number.

Out: [1] -> [1] -> [2] -> [3] -> [4] -> [4] -> [5] -> [6]
```

Imagine choosing from the fronts of several sorted piles of cards. Removing a front card exposes just one new candidate from that pile. There can be up to 10,000 lists and 10,000 nodes total.

## Prerequisite concepts

- A linked-list node stores a value and a `next` reference. The head is the first node, or `null` for an empty list.
- A dummy node gives you a place to attach the first result. Keep a tail reference to append subsequent nodes in constant time.
- A min-heap, exposed as Java's `PriorityQueue`, removes the smallest available item first. A comparator tells it to compare node values.
- Merging two sorted lists compares their current heads and takes the smaller one. You can repeat that operation in rounds to merge larger groups.

## Progressive hints

1. Where is the smallest unmerged value in each list?
2. How could you find the smallest across all those heads by scanning them?
3. After choosing a head, which one of the candidates changes?
4. What collection can maintain the smallest candidate without a fresh scan?
5. Alternatively, how can a tournament of pairwise merges prevent a growing result from being merged with every list one at a time?

## Brute-force implementation with detailed comments

The [scan-all-heads implementation](brute-force/Solution.java) clones the array of head references. For each output position, it examines every current head to find the minimum, appends a copy of that node's value, and advances only the winning list. It stops when every head is empty. This approach makes the selection rule easy to see but repeats many comparisons.

## Step-by-step dry run

Start with the three lists in the diagram. Entries below show the candidate values, with a label for their source. They are displayed in sorted order for readability. A heap only guarantees access to the minimum.

| Candidates | Remove | Add from same list | Output so far |
|---|---|---|---|
| 1A, 1B, 2C | 1A | 4A | 1 |
| 1B, 2C, 4A | 1B | 3B | 1, 1 |
| 2C, 3B, 4A | 2C | 6C | 1, 1, 2 |
| 3B, 4A, 6C | 3B | 4B | 1, 1, 2, 3 |
| 4A, 4B, 6C | 4A | 5A | 1, 1, 2, 3, 4 |
| 4B, 5A, 6C | 4B | None | 1, 1, 2, 3, 4, 4 |
| 5A, 6C | 5A | None | 1, 1, 2, 3, 4, 4, 5 |
| 6C | 6C | None | 1, 1, 2, 3, 4, 4, 5, 6 |

Equal values may be removed in either order. The resulting value sequence is the same.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–11 | Document the judge's node type and declare the solution class. |
| 12–15 | Start a helper for two sorted lists. Create a dummy, a tail called `Temp`, and a reference for each new node. |
| 17–23 | While both lists have values, copy the first list's head if its value is smaller or equal. Attach the copy and advance that input. |
| 24–29 | Otherwise copy, attach, and advance the second list's head. |
| 30–31 | Advance the output tail and repeat the comparison. |
| 32–37 | Append copies of any nodes still in the first list. |
| 38–43 | Append copies of any nodes still in the second list. |
| 44–46 | End the chain and return its real head. The new tail already has no successor. |
| 47–48 | Start the full merge and handle a missing or empty array of list heads. |
| 50–52 | Set the first pairing distance to 1. Continue while two groups may remain. |
| 53–55 | Merge heads at positions `i` and `i + interval`, storing the result at the earlier position. Jump over both groups for the next pair. |
| 56–57 | Double the distance so the next round pairs the larger groups. |
| 59–62 | Return the merged head in slot 0 and close the method and class. |

## Optimized implementation

The [heap implementation](optimized/Solution.java) adds one head from each nonempty list. Repeatedly remove the smallest candidate, append its value to the output, and add that candidate's successor. It leaves input chains and the input array intact. The original's pairwise approach already has a comparable worst-case running time. The heap version avoids copying intermediate groups.

## Time and space complexity derivation

Let `k` be the number of lists, `h` the number of nonempty lists, and `N` their combined length. The scan-all-heads baseline makes `N` selections and one final scan, each looking at all `k` positions. That is `O(k(N + 1))` time and `O(k)` auxiliary space, besides the result.

The heap adds at most one candidate per active list. It scans the input heads once and does at most one insertion and one removal per node. Its time is `O(k + N log(h + 1))`, with `O(h)` auxiliary space and `O(N)` output storage. In the original, each round copies at most `N` nodes and the number of paired slots across all rounds is less than `k`. For two or more lists, this gives `O(k + N log k)` time and up to `O(N log k)` node allocations across rounds. Earlier copies can remain reachable through inactive array slots.

## Explanation of why the algorithm works

The head of any sorted, nonempty suffix is its minimum. The heap holds exactly one head from each suffix, so the value it removes is the minimum across all unmerged nodes. After removal, adding the successor restores the same rule for the next step. Each individual list advances one node at a time, so every input value is appended once in nondecreasing order.

The original follows a separate rule. Every saved group is a sorted merge of a disjoint range of input lists. Pairwise merging preserves order and combines two ranges into one, until the result at slot 0 covers every input.

## Edge cases and test cases

| Lists | Expected | Why |
|---|---|---|
| `[]` | `[]` | No inputs |
| `[[],[],[]]` | `[]` | No nodes to enqueue |
| `[[-10000,10000]]` | `[-10000,10000]` | One list and boundary values |
| `[[],[-4,-4,0],[],[0],[5]]` | `[-4,-4,0,0,5]` | Empty groups, negatives, and duplicates |

The [fixtures](tests/cases.json) and [runner](tests/Test.java) check complete sequences, including 1,000 reproducible generated cases compared with flattening and sorting.

## Common beginner mistakes

- Adding `null` heads to a Java priority queue.
- Forgetting to enqueue a removed node's successor, which drops the rest of its list.
- Advancing every list after choosing just one head.
- Returning the dummy itself, adding an extra zero to the result.

## Interview follow-up questions

- **Can you reuse input nodes?** Yes, if modifying the inputs is allowed. Save the chosen node's old successor before relinking it.
- **Why use balanced merges?** A node participates in at most a logarithmic number of merge rounds, while repeatedly merging into one growing result can copy early nodes many times.
- **Can the heap work with sorted streams?** Yes. Keep one next value per stream and read a replacement only from the stream you chose.

## Related practice problems

- [Merge Two Sorted Lists](../0021-merge-two-sorted-lists/README.md) (Easy) develops the pairwise merge helper.
- [Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) (Easy) applies minimum selection to two arrays.
- [Kth Smallest Element in a Sorted Matrix](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/) (Medium) can use a heap with sorted rows and stop after a fixed number of removals.

## Quick revision notes

- Each current head is the minimum of one remaining list.
- Keep just the heads in a min-heap. Pop one, append its value, and add its successor.
- Balanced pairwise merges also avoid scanning all lists for every output value.
