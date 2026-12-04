# 761. Special Binary String — Hard

[LeetCode problem](https://leetcode.com/problems/special-binary-string/)

## Beginner-friendly problem explanation

A special binary string has equal numbers of 1s and 0s, and no prefix has more 0s than 1s. Think of 1 as an opening parenthesis and 0 as closing it. You may swap adjacent nonempty special substrings. Find the lexicographically largest string obtainable.

```text
101100 = (10)(1100)
swap the two balanced siblings:
110010 = (1100)(10)
```

## Prerequisite concepts

- Balance is ones minus zeroes; a valid special string ends at zero and never drops below zero.
- A primitive block is one that first returns to its starting balance at its end.
- Reading from left to right, the first differing digit decides which equal-length string is larger.

## Progressive hints

1. Where does the first top-level special block end?
2. Can a primitive block change its outer 1 and 0?
3. What can be improved inside each block before reordering siblings?

## Brute-force implementation with detailed comments

The exhaustive reference explores all reachable strings with a queue. For each position, find each special substring and immediately following special substring, swap them, and add unseen results. This directly enforces the operation but only scales to short inputs. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `11011000`, the outer `1…0` encloses `101100`. Inside, the two blocks are `10` and `1100`. Put `1100` first to obtain `110010`, then wrap it with the original outer pair, giving `11100100`.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–9 | Start a balance, block start, and list of results. Increase balance on 1 and decrease on 0. |
| 11–15 | At balance zero, recursively maximize the inside of that completed block, wrap it in 1 and 0, and begin the next block. |
| 17–23 | Sort the optimized blocks descending and join them. |

## Optimized implementation

Parse the input as nested blocks with a shared index. Recursively optimize each block's child list, sort its optimized siblings descending, and wrap each closed block. This is the same strategy as the original but avoids creating an input substring for each recursive call. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

If S states are reachable, the exhaustive version may test O(n³) pairs of neighboring substring boundaries per state and copy/check O(n) characters per pair. Its upper bound is O(S n⁴) time and O(Sn) space. The recursive approaches manipulate one block per nested pair. A loose bound including repeated string assembly and sorting is O(n² log(n+1)) time. The original can retain O(n²) substring characters along a deep chain; using a shared cursor avoids those input copies.

## Explanation of why the algorithm works

Special substrings correspond to complete consecutive sibling blocks at some nesting depth. Adjacent swaps can reorder siblings while each enclosing pair stays in place. Recursively choosing the best inside each block is therefore safe. At one depth the primitive blocks cannot be proper prefixes of one another: a complete smaller block would return to balance zero before the larger one closes. As a result, sorting them descending gives the largest possible concatenation.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"11011000"` | `"11100100"` | Reorder nested sibling blocks |
| `"10"` | `"10"` | One primitive block |
| `"101100"` | `"110010"` | A larger sibling moves first |
| `"101010"` | `"101010"` | Identical sibling blocks |
| `"111000"` | `"111000"` | One nested chain |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Sorting all individual bits can destroy the special-string property or require illegal swaps.
- Splitting when the balance merely decreases can break a group.
- Optimizing only the top level misses improvements inside nested blocks.

## Interview follow-up questions

- **Can the largest output start with fewer ones?** Lexicographic comparison favors a 1 at the first difference, but only legal whole-block moves are allowed.
- **Why sort primitive blocks directly?** A complete primitive block cannot prefix another primitive block at the same level.

## Related practice problems

- [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) (Easy) uses matching nested boundaries.
- [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) (Medium) explores the same nonnegative balance rule.

## Quick revision notes

- Parse first-return blocks.
- Maximize inside each block, sort siblings descending, then concatenate.
