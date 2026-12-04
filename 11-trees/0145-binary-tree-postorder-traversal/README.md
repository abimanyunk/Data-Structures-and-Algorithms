# 145. Binary Tree Postorder Traversal — Easy

[LeetCode problem](https://leetcode.com/problems/binary-tree-postorder-traversal/)

## Beginner-friendly problem explanation

Visit every node in this order: its entire left subtree, its entire right subtree, then the node itself. Return the values in visit order. Think of a parent task that is ready only after both child tasks finish.

```text
     4
   /   \
  2     6
 /       \
1         7     postorder: 1, 2, 7, 6, 4
```

## Prerequisite concepts

- A null child represents an empty subtree.
- A stack processes the most recently pushed node first.
- Reversing a root-right-left traversal produces left-right-root across the tree.

## Progressive hints

1. Where should the root appear in the result?
2. Can a recursive helper fill one result list for both children?
3. Which traversal would become postorder if you reversed its entire result?

## Brute-force implementation with detailed comments

The direct recursive baseline builds separate lists for both subtrees and appends the current node after them. This matches the definition but may repeatedly copy intermediate lists. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For the pictured tree, the iterative variant produces `4,6,7,2,1` by visiting root, right, then left. Reverse that list to get `1,2,7,6,4`. The root is now last.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–16 | Document the judge's node class and declare the solution. |
| 17–21 | Create a fresh result list, fill it with the helper, and return it. |
| 22–24 | For a non-null node, visit its left subtree first. |
| 25–29 | Visit the right subtree and then append the node's own value. Null calls add nothing. |

## Optimized implementation

Push non-null nodes onto a stack in left-before-right order. Popping therefore visits the right child first. Collect root-right-left values and reverse them once. The original is already linear and writes final order directly with recursion. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The copying baseline may copy a node's value once per ancestor, giving O(n²) time on a chain and O(n+h) peak live temporary storage and stack. The original and iterative variants touch each node a constant number of times, giving O(n) time and O(h) auxiliary stack space beside the output.

## Explanation of why the algorithm works

Pushing left before right makes the stack finish a right subtree before returning to the left one. Reversing root-right-left reverses the order of the two subtree blocks and puts their parent last. The same argument applies inside each subtree, yielding postorder everywhere.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,null,2,3]` | `[3,2,1]` | Visit a right subtree before the root |
| `[]` | `[]` | Empty tree |
| `[8]` | `[8]` | One node |
| `[4,2,6,1,3,5,7]` | `[1,3,2,5,7,6,4]` | Both full subtrees |
| `[2,2,2]` | `[2,2,2]` | Equal values are all visited |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Appending a node before both child traversals changes the order.
- Pushing right then left gives the wrong sequence to reverse.
- Using values to track visitation can confuse distinct nodes with the same value.

## Interview follow-up questions

- **Why use postorder to free a tree?** Children can be handled before their parent reference is removed.
- **Can you avoid reversing?** Use stack frames to mark when both children have been scheduled, then append on return.

## Related practice problems

- [Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) (Easy) places the visit between children.
- [Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) (Easy) computes information after examining both children.

## Quick revision notes

- Target order is left, right, node.
- Root-right-left reversed yields postorder.
