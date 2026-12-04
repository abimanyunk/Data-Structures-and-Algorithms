# 590. N-ary Tree Postorder Traversal — Easy

[LeetCode problem](https://leetcode.com/problems/n-ary-tree-postorder-traversal/)

## Beginner-friendly problem explanation

An N-ary tree can have any number of children per node. For postorder, visit a node's children in their listed order, then visit the node itself. Children may themselves have children, so finish each whole subtree before moving to its next sibling.

```text
       1
   /   |   \
  3    2    4
 / \
5   6       visit: 5,6,3,2,4,1
```

## Prerequisite concepts

- Each node carries a list of children, not just two named links.
- A recursive helper can process each child using the same traversal rule.
- A stack frame can remember the next child a node still needs to process.

## Progressive hints

1. Where should a leaf value go?
2. How do you make sure a parent is appended only after its last child?
3. If using your own stack, what state tells you when to return to a parent?

## Brute-force implementation with detailed comments

Compute a separate result list for each subtree. Concatenate child results left to right, and then append the root value. This is a direct translation of the recursive definition, but it copies intermediate results. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For the shown root 1, process 3 first. Its children 5 and 6 append before 3. The next two subtrees are leaves 2 and 4. Once all three children of 1 are finished, append 1.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–20 | Describe the judge's multi-child node type and declare the solution class. |
| 21–25 | Return an empty result on null, otherwise allocate one output list. |
| 27–32 | Call the DFS helper and return the list it fills. |
| 34–38 | Traverse each child in its stored order. |
| 39–42 | Append the parent after all of its children. |

## Optimized implementation

Simulate recursion with one stack frame per active ancestor. Each frame remembers the position of its next child. When there are no remaining children, pop the frame and append its node's value. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The baseline can copy each of n values once per ancestor, taking O(n²) time on a chain, with O(n+h) live intermediate storage and frames for height h. The original and explicit-frame methods process each node and child link a constant number of times for O(n) time and O(h) stack space, outside the output.

## Explanation of why the algorithm works

A frame remains on the stack until every child has been pushed and fully processed. Because the top child frame finishes before the parent continues, all descendants of each child are appended in their required order. Only then is the parent appended. That is exactly the postorder rule.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,[3,[5],[6]],[2],[4]]` | `[5,6,3,2,4,1]` | Process several children in left-to-right order |
| `null` | `[]` | Empty tree |
| `[7]` | `[7]` | One node |
| `[9,[8,[7,[6]]]]` | `[6,7,8,9]` | Deep chain |
| `[1,[2],[3,[4]],[5,[6],[7]]]` | `[2,4,3,6,7,5,1]` | Honor the listed child order across several branches |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Appending on the first visit gives preorder.
- Pushing all children in list order onto a simple LIFO stack reverses their visitation unless you compensate.
- Treating children as unordered can change the expected output.

## Interview follow-up questions

- **Why use explicit frames?** They avoid relying on recursion depth and preserve the same visit order.
- **Can you reverse a modified preorder?** Yes, but choose the preorder child direction so reversing it restores the original child order.

## Related practice problems

- [Binary Tree Postorder Traversal](https://leetcode.com/problems/binary-tree-postorder-traversal/) (Easy) has two child slots.
- [N-ary Tree Preorder Traversal](https://leetcode.com/problems/n-ary-tree-preorder-traversal/) (Easy) places each parent first.

## Quick revision notes

- Process all children left to right, then the parent.
- A frame needs only the current node and the next child index.
