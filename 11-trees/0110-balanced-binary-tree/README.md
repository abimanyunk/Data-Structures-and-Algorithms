# 110. Balanced Binary Tree — Easy

[LeetCode problem](https://leetcode.com/problems/balanced-binary-tree/)

## Beginner-friendly problem explanation

A binary tree is height-balanced if at every node, the tallest branch on the left and the tallest branch on the right differ in length by at most one. It is possible for the root to pass that check while a child fails it. An empty tree is balanced.

```text
  1             at node 1: left height 2, right height 0
 /
2               difference 2 -> unbalanced
/
3
```

## Prerequisite concepts

- Use height 0 for an empty subtree and 1 for a leaf.
- A nonempty subtree has height `1 + max(leftHeight,rightHeight)`.
- An error marker such as −1 can report imbalance using the same return value that reports height.

## Progressive hints

1. Could you calculate the left and right heights separately for every node?
2. What repeated work would that cause on nested subtrees?
3. Can one recursive call tell its parent both height and whether the entire subtree is balanced?

## Brute-force implementation with detailed comments

The baseline visits every node and recomputes both child heights from scratch. It checks both descendants as well as the root. This direct approach repeats height calculations. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `1 → 2 → 3` along left links, node 3 returns height 1. Node 2 sees heights 1 and 0 and returns 2. Node 1 sees 2 and 0, returns the imbalance marker, and the public method returns false.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Call the height checker and interpret any result other than −1 as balanced. |
| 6–7 | An empty subtree has height zero. |
| 9–13 | Compute child heights; immediately propagate −1 from an unbalanced child. |
| 15–17 | Return −1 if the child heights differ by more than one. |
| 19–21 | Otherwise return one plus the taller child height. |

## Optimized implementation

Process children before their parent. Return the height for a balanced subtree and −1 for any unbalanced subtree. This is the same single-pass idea as the submitted original. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The baseline may recalculate heights down a long branch once for each ancestor, taking Θ(n²) time on a chain when it visits every node. The optimized and original versions visit nodes at most once, giving O(n) time. Both use O(h) recursion space for tree height h.

## Explanation of why the algorithm works

The empty subtree correctly returns height zero. If either child reports imbalance, the larger subtree is also unbalanced. Otherwise their returned heights are accurate, so checking the local difference and computing the new height gives the correct report by induction.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[3,9,20,null,null,15,7]` | `true` | Subtree heights may differ by one |
| `[1,2,2,3,3,null,null,4,4]` | `false` | A height difference larger than one |
| `[]` | `true` | The empty tree is balanced |
| `[1,2,null,3]` | `false` | A left chain |
| `[1,2,3,4,null,null,5,6,null,null,7]` | `false` | Root heights match but descendants are unbalanced |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Checking the root only misses deeper failures.
- Checking node counts instead of heights answers a different question.
- Using −1 for null and also for imbalance makes the two cases indistinguishable.

## Interview follow-up questions

- **Can you report the first failing node?** Return a result object with the height and a reference to a failing node.
- **When does the optimized method short-circuit?** As soon as one child reports failure, no other child can restore balance.

## Related practice problems

- [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) (Easy) computes the height recurrence.
- [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) (Easy) also combines child heights at a parent.

## Quick revision notes

- Check the condition at every node.
- Return height for success and −1 for failure.
