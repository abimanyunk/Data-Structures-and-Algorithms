# 21. Merge Two Sorted Lists — Easy

[LeetCode problem](https://leetcode.com/problems/merge-two-sorted-lists/) · Linked lists · Merge

## Beginner-friendly problem explanation

Imagine two queues of number cards, each already arranged from smallest to largest. Look at the front card of each queue. Take the smaller one, compare the new front cards, and keep going until the output is one sorted queue. Here the cards are nodes. The current problem statement asks you to join the original nodes by changing their links.

```text
first:    [1a] -> [2] -> [4a]
second:   [1b] -> [3] -> [4b]
merged:   [1a] -> [1b] -> [2] -> [3] -> [4a] -> [4b]
```

The letters distinguish nodes with equal values. Keep both copies. Either input may be empty, and if both are empty, return `null`.

## Prerequisite concepts

- A list's head identifies its first node. Moving to `head.next` consumes one node from the front of the unmerged suffix.
- Nondecreasing means each next value is at least as large as the preceding value. Equal values are allowed.
- A tail reference keeps track of the last appended node. A dummy node gives you a starting tail even when the output is empty.
- Two nodes can have the same value while being different objects. Reusing a node means attaching the object, not building a copy with the same value.

## Progressive hints

1. For two sorted lists, where is the smallest unmerged value in each one?
2. When you attach one of the heads, which input reference advances?
3. Where should the next chosen node be linked?
4. If one input is exhausted, do you need to compare any more values in the other input?

## Brute-force implementation with detailed comments

The [collect-and-sort baseline](brute-force/Solution.java) gathers references to both lists' nodes, sorts those references by value, and reconnects the nodes in order. It does not exploit the input ordering. Collect nodes before modifying links so a traversal does not lose its way. Set the final node's next link to `null` so old connections cannot remain in the result.

## Step-by-step dry run

Merge `[1a,2,4a]` and `[1b,3,4b]`. The optimized version chooses the first list on ties.

| Front of first | Front of second | Action | Merged prefix |
|---|---|---|---|
| 1a | 1b | Attach 1a | 1a |
| 2 | 1b | Attach 1b | 1a → 1b |
| 2 | 3 | Attach 2 | 1a → 1b → 2 |
| 4a | 3 | Attach 3 | 1a → 1b → 2 → 3 |
| 4a | 4b | Attach 4a | 1a → 1b → 2 → 3 → 4a |
| Empty | 4b | Attach the remaining suffix | 1a → 1b → 2 → 3 → 4a → 4b |

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json). This historical submission copies values into new nodes. It passes the local value-based tests. The two educational implementations also pass node-identity checks for the current requirement to splice the original nodes.

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–10 | Comment describes the node type supplied by the judge. |
| 11–12 | Define the solution class and accept the heads of the two inputs. |
| 13–14 | Create a dummy `Head` and start the tail `Temp` there. |
| 15–16 | While both inputs still have a node, create a variable to hold the chosen value. |
| 17–20 | If the first front value is strictly smaller, save it and advance the first input. |
| 21–24 | Otherwise save the second front value and advance the second input. This also handles ties. |
| 25–28 | Allocate a new copy of the chosen value, append it, advance the tail, and finish the iteration. |
| 29–34 | If nodes remain in the first list, append a copy of each and advance both the output tail and the first input. |
| 35–40 | Do the same for any remaining nodes in the second list. |
| 41–43 | Return the first output node by skipping the dummy. |

## Optimized implementation

The [splice-based Java implementation](optimized/Solution.java) attaches the chosen input node as-is. It advances that input reference before choosing again. Once one list is empty, link the entire remaining chain to the tail with one assignment. The original also uses a linear merge but allocates a new node for each value.

## Time and space complexity derivation

Let `N` be the combined input length. The baseline collects and relinks in linear time, with sorting taking `O(N log N)` worst-case time. Its reference array and sort workspace take `O(N)) extra space.

Both merge scans take `O(N)` time. The original allocates `N` result nodes and uses constant working space beyond that new output. The optimized version reuses the input nodes and uses `O(1)` additional space for the dummy and a few references.

## Explanation of why the algorithm works

Every unmerged suffix is still sorted, so its head is its minimum. The smaller of the two heads is therefore the smallest unmerged node overall. Appending that node extends the sorted prefix, and advancing its list consumes exactly one input node. When only one suffix remains, its values follow the last appended value and it is already sorted. Attaching it completes the merged list and preserves every node once.

## Edge cases and test cases

| First | Second | Expected | What it checks |
|---|---|---|---|
| `[]` | `[]` | `[]` | No output node |
| `[]` | `[0]` | `[0]` | Attach the remaining list immediately |
| `[1,2,4]` | `[1,3,4]` | `[1,1,2,3,4,4]` | Merge interleaving and equal values |
| `[-3,-1]` | `[0,2]` | `[-3,-1,0,2]` | One list is exhausted first |
| `[2,2]` | `[2]` | `[2,2,2]` | Keep all duplicates |

See the [fixtures](tests/cases.json) and [Java harness](tests/Test.java). The harness also checks every pair of sorted lists up to length four over values −1, 0, and 1, and checks node reuse for both educational variants.

## Common beginner mistakes

- Checking `node.val` when the list is already empty.
- Advancing both inputs after attaching just one node, which drops the other node.
- Ending the merge as soon as one list ends and forgetting its remaining partner.
- Returning the dummy, which adds an extra zero, or copying nodes when the contract asks for splicing.

## Interview follow-up questions

- **Can you avoid modifying the inputs?** Copy the selected values into new nodes. This costs one allocation per result node.
- **What about merging more than two lists?** Merge pairs in rounds or use a min-heap of the unmerged heads.
- **How would you guarantee a tie order?** Define which input wins on equal values and apply that comparison consistently.

## Related practice problems

- [Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) (Easy) applies the same sorted merge reasoning to arrays.
- [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) (Hard) extends the selection to many list heads.
- [Sort List](https://leetcode.com/problems/sort-list/) (Medium) uses merge as a building block for linked-list sorting.

## Quick revision notes

- Compare front nodes only. Attach the smaller one and advance that input.
- Once an input is empty, attach the other suffix.
- Return `dummy.next`, with all duplicates preserved.
