# 19. Remove Nth Node From End of List — Medium

[LeetCode problem](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) · Linked lists · Two pointers

## Beginner-friendly problem explanation

A linked list is a chain of nodes. Each node stores a value and a link called `next`. Start counting from the last node, with the last counting as 1. For `1 → 2 → 3 → 4 → 5` and `n = 2`, the target is node 4. Change the link from node 3 to node 5, then return the first node of the remaining chain.

```text
before: [1] -> [2] -> [3] -> [4] -> [5] -> null
from end: 5      4      3      2      1
after:  [1] -> [2] -> [3] -------> [5] -> null
```

The list has 1–30 nodes and `n` is always a valid position. You may have to remove the first node or return an empty list. Repeated values do not affect which position to remove.

## Prerequisite concepts

- `head` is the reference to the first node. Each node only points forward, so you cannot walk backward from the end.
- To remove a node, reach its predecessor and change that predecessor's `next` link.
- A dummy node is a temporary node just before the head. It gives the real head a predecessor and makes head removal use the same assignment as other removals.

## Progressive hints

1. In a list of five nodes, what zero-based position from the front is second from the end?
2. If you know the length `m`, what front index corresponds to the `n`th node from the end?
3. How could two walking references maintain a fixed gap without first knowing the length?
4. If the front reference is at the tail, where should the slower reference be to change one link?

## Brute-force implementation with detailed comments

The [two-pass baseline](brute-force/Solution.java) counts the nodes, then computes the target's zero-based front index `length - n`. Walk that many steps from the dummy to reach the predecessor. Use `before.next = before.next.next` to bypass the target. This baseline is already linear and uses constant extra memory. The follow-up improves the traversal strategy by avoiding a separate length pass.

## Step-by-step dry run

Take `1 → 2 → 3 → 4 → 5`, `n = 2`. The baseline counts 5 nodes and moves three links from the dummy to reach node 3.

| One-scan step | Slow | Fast | Explanation |
|---|---|---|---|
| Start | Dummy | Dummy | The dummy points to node 1 |
| Open gap | Dummy | 2 | Advance fast twice |
| Move together | 1 | 3 | Both advance once |
| Move together | 2 | 4 | The gap is still two |
| Move together | 3 | 5 | Fast is at the tail |
| Bypass | 3 | 5 | Change `3.next` from node 4 to node 5 |

Return the dummy's next node, which still points to node 1 in this example.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–10 | Comment describing the node type provided by the judge. The local harness provides the real class. |
| 11–12 | Define the solution and accept the list head and position from the end. |
| 13–14 | Create a dummy node and connect it to the real head. |
| 15–16 | Start both references at the dummy. |
| 17–18 | Advance the `end` reference to create a gap of `n` links. |
| 19–20 | If it reaches the tail while opening the gap, the valid-input guarantee means `n` equals the list length. Return from the original second node. |
| 21–22 | Close the special-case check and gap loop. |
| 23–25 | Walk both references together until `end` reaches the tail. |
| 26–27 | End the loop and reconnect the predecessor directly to the target's successor. |
| 28–30 | Return the real head and close the method and class. |

## Optimized implementation

The [gap-based Java version](optimized/Solution.java) also puts `fast` exactly `n` links ahead of `slow`. It uses one removal rule for all positions. If the initial advance already lands fast on the tail, slow stays at the dummy, so bypassing its successor removes the real head.

## Time and space complexity derivation

Let `m` be the number of nodes. The baseline reads `m` nodes and then advances `m - n` links. The gap-based version moves fast across at most `m` links and slow across `m - n` links. Both cost `O(m)) time and `O(1)` auxiliary space. The gap-based method starts locating the predecessor during traversal instead of doing a separate scan just to learn the length.

## Explanation of why the algorithm works

Number the real nodes 1 through `m` from the front and the dummy 0. At the end of the initial advance, the indexes of fast and slow differ by `n`. Moving both by one preserves this gap. When fast reaches index `m`, slow is at index `m - n`. Its successor is at `m - n + 1`, exactly the node with `n - 1` nodes after it. Linking slow to that successor's successor removes just that node.

## Edge cases and test cases

| Input | n | Expected | What it checks |
|---|---:|---|---|
| `[1,2,3,4,5]` | 2 | `[1,2,3,5]` | Remove a middle node |
| `[1]` | 1 | `[]` | Remove the only node |
| `[1,2]` | 1 | `[1]` | Remove the tail |
| `[1,2]` | 2 | `[2]` | Remove the head |
| `[7,7,9]` | 2 | `[7,9]` | Remove by position despite equal values |

The [fixtures](tests/cases.json) and [Java harness](tests/Test.java) cover every removal position for each permitted list length. The harness checks that the returned chain contains precisely the original surviving node objects in order.

## Common beginner mistakes

- Treating the last node as position zero from the end.
- Moving fast to `null` while using a stopping condition designed for fast at the last node.
- Comparing values to identify the target. Equal values can occur at different positions.
- Returning the original `head` reference even after removing it.

## Interview follow-up questions

- **What if `n` could be invalid?** Decide on an error or no-change result, and detect a nonpositive gap or an advance beyond the list.
- **Can you solve it without a dummy?** Yes. First handle the case when the target is the head, because there is no predecessor in that case.
- **What if the node is in a doubly linked list?** With a tail reference, follow predecessor links directly and update the links on both sides of the target.

## Related practice problems

- [Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/) (Easy) uses a different fast/slow relationship.
- [Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) (Easy) compares references that advance at different speeds.
- [Remove Linked List Elements](https://leetcode.com/problems/remove-linked-list-elements/) (Easy) uses a dummy and bypass links for value-based removal.

## Quick revision notes

- Open a gap of `n` from the dummy, then walk both references until fast reaches the last node.
- Slow stops immediately before the target. Bypass it and return `dummy.next`.
- Removing a node changes links. No shifting or copying of values is required.
