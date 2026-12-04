# 94. Binary Tree Inorder Traversal — Easy

[LeetCode problem](https://leetcode.com/problems/binary-tree-inorder-traversal/)

## Beginner-friendly problem explanation

Return the values in a binary tree in this order: visit the entire left subtree, then the current node, then the entire right subtree. Apply the same rule to each subtree. Inorder traversal of an arbitrary tree does not sort its values.

```text
    1
     \
      2
     /
    3       result: [1, 3, 2]
```

## Prerequisite concepts

- A binary node can have a left child, a right child, both, or neither.
- Recursion processes a subtree by applying the same rule to its root.
- A stack remembers nodes whose left subtrees are still being processed.

## Progressive hints

1. What is the answer for a null root?
2. When should the current value be appended relative to its children?
3. What would you put on a stack while walking left?

## Brute-force implementation with detailed comments

The recursive list-building baseline asks for a new result from each subtree, then concatenates those results around the current value. It mirrors the definition but can repeatedly copy the same values. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

With `[1,null,2,3]`, push 1. Its left is empty, so pop and append 1, then move to 2. Push 2 and descend left to 3, push it, then pop and append 3. Pop and append 2 last.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–16 | Document the judge's tree node and declare the solution. |
| 17 | Allocate a result list as an instance field. |
| 18–21 | The helper returns immediately on null. The print statement logs the current value before recursion. |
| 22–25 | Traverse left, append the current value, traverse right, then return an unused marker. The helper's name says preorder, but the append order is inorder. |
| 27–31 | Invoke the helper and return the accumulated field. A reused solution object would retain previous values. |

## Optimized implementation

Use an explicit stack and a fresh output list per invocation. Walk left while there are nodes. When left is exhausted, pop, append, and continue on the popped node's right. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The copying baseline can take O(n²) time on a skewed tree because values are copied at every ancestor. Its peak live list storage is O(n), plus recursion depth O(h). Both direct traversals take O(n) time and O(h) stack space, apart from the n returned values.

## Explanation of why the algorithm works

A node is popped only after its entire left subtree has been visited. Appending then satisfies the left-before-root rule. Its right subtree is started only after that append. Each reachable node enters and leaves the stack once.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,null,2,3]` | `[1,3,2]` | A right child can have a left descendant |
| `[]` | `[]` | Empty tree |
| `[7]` | `[7]` | One node |
| `[4,2,6,1,3,5,7]` | `[1,2,3,4,5,6,7]` | Both subtrees have depth |
| `[2,5,1]` | `[5,2,1]` | Traversal is not a numeric sort |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). Each check uses a fresh solution object, matching the archived method's single-call setup.

## Common beginner mistakes

- Appending when pushing produces a different traversal order.
- Forgetting to continue at the popped node's right omits a subtree.
- Reusing one output field without clearing it mixes separate calls.

## Interview follow-up questions

- **When is the result sorted?** When the input meets the binary search tree ordering rule.
- **What is the worst height?** A chain of n nodes has height n, so the stack can be linear.

## Related practice problems

- [Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/) (Easy) visits the root before its children.
- [Binary Tree Postorder Traversal](https://leetcode.com/problems/binary-tree-postorder-traversal/) (Easy) visits it afterward.

## Quick revision notes

- Order is left, node, right.
- Push left; pop and visit; go right.
