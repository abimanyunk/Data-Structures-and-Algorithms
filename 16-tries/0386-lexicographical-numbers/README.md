# 386. Lexicographical Numbers — Medium

[LeetCode problem](https://leetcode.com/problems/lexicographical-numbers/)

## Beginner-friendly problem explanation

List the integers from 1 to n in dictionary order, as if they were written in a column of text. `10` appears after `1` but before `2`, because the first digit of `10` is 1. The requested output still contains integers.

```text
n = 13
1
├─ 10
├─ 11
├─ 12
└─ 13
2, 3, ..., 9     each comes after the whole 1 group
```

## Prerequisite concepts

- Dictionary order compares characters from the front. If one sequence is a prefix of another, the shorter one comes first.
- Appending digit d to prefix p gives `10*p+d`.
- A prefix tree is a mental model in which children add the next digit.

## Progressive hints

1. What order do you get by sorting the decimal strings?
2. After visiting 1, which is its smallest possible child?
3. When a prefix has no valid child, which siblings can come next?

## Brute-force implementation with detailed comments

Write the integers as decimal strings, sort those strings, and parse them back. This reproduces dictionary order directly but uses sorting and extra text. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For n=13, visit 1, then try children 10, 11, 12, and 13. They have no legal children. Child 14 exceeds the limit, so return to the top level and visit 2 through 9.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–7 | Start at 1 and emit the current value exactly n times. |
| 8–9 | Descend to the first child when multiplying by ten stays in bounds. |
| 10–15 | Otherwise remove trailing digits until a next sibling is possible. A final digit 9 cannot gain another sibling within the same prefix. |
| 16–22 | Move to the next sibling and return the list after the last emission. |

## Optimized implementation

Traverse the implicit prefix tree in preorder. Start from roots 1 through 9 in increasing order. For each emitted prefix, visit available digits 0 through 9 below it. The original does the same walk iteratively using O(1) auxiliary space. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

Let d be the number of decimal digits in n. Text sorting uses O(n log n · d) time and O(nd) extra text storage. In the tree traversal, every number is emitted once and each node checks at most ten children, so time is O(n). Recursive depth is O(d). The original's arithmetic traversal takes O(n) total time because each downward move can be undone at most once, and it uses O(1) auxiliary space beyond output.

## Explanation of why the algorithm works

A prefix must be listed before its extensions. Visiting children in digit order makes their entire subtrees appear in the correct first-differing-digit order. Each integer from 1 through n has exactly one valid digit path, so the traversal covers every number once.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `1` | `[1]` | Smallest input |
| `2` | `[1,2]` | No nested prefix |
| `10` | `[1,10,2,3,4,5,6,7,8,9]` | A child comes before a later root |
| `13` | `[1,10,11,12,13,2,3,4,5,6,7,8,9]` | Stop siblings at the bound |
| `21` | `[1,10,11,12,13,14,15,16,17,18,19,2,20,21,3,4,5,6,7,8,9]` | Backtrack from a final digit 9 |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Sorting numeric values does not give dictionary order.
- Starting a top-level prefix at zero creates invalid numbers.
- Ignoring the input bound can emit a prefix larger than n.

## Interview follow-up questions

- **Need O(1) auxiliary space?** Use the original arithmetic walk, climbing prefixes by dividing by ten.
- **Find only the k-th entry?** Count the sizes of prefix subtrees so you can skip entire groups.

## Related practice problems

- [K-th Smallest in Lexicographical Order](https://leetcode.com/problems/k-th-smallest-in-lexicographical-order/) (Hard) skips whole prefix groups.
- [Implement Trie](https://leetcode.com/problems/implement-trie-prefix-tree/) (Medium) builds a prefix tree explicitly.

## Quick revision notes

- Emit the prefix, then its children in increasing digit order.
- Bound every visited prefix by n.
