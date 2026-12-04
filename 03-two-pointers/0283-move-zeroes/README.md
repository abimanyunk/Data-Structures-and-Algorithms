# 283. Move Zeroes — Easy

[LeetCode problem](https://leetcode.com/problems/move-zeroes/)

## Beginner-friendly problem explanation

Move every zero to the end of the same array. Keep all other values in their original order. For example, `[0,1,0,3,12]` turns into `[1,3,12,0,0]`. Think of packing nonzero items into open slots at the front.

```text
read:   0  1  0  3  12
keep:      1     3  12
result: 1  3 12 | 0  0
```

## Prerequisite concepts

- Two indexes can read and write the same array at different speeds.
- A stable operation preserves the order of survivors.
- A prefix starts at index zero; the remaining suffix comes after it.

## Progressive hints

1. What happens if you shift the entire suffix after each zero?
2. Can you write just the nonzero items to the front?
3. How do you know where the trailing zeros should begin?

## Brute-force implementation with detailed comments

On each encountered zero, shift the remaining active values left and put a zero at the end of the active range. Shrink that range and recheck the same position because a new item moved into it. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

Start `write` at 0. Skip the first zero, put 1 at index 0, skip the second zero, put 3 at index 1, and put 12 at index 2. Then fill indexes 3 and 4 with zeros.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–5 | Start `left` at zero as the next available nonzero slot. Use `right` to inspect every position. |
| 6–9 | If the current value is nonzero, swap it with the value at `left`. The swap can be with its own position. |
| 10–14 | Grow the kept prefix and finish the scan. Swapped zeros accumulate after the prefix. |

## Optimized implementation

Compact nonzero values to the front in their original order. Then fill the remaining suffix with zeros. Avoid rewriting a survivor if it is already in its destination slot. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

Repeated shifts may move n−1, n−2, and so on, for O(n²) time and O(1) space. The original and optimized solutions do a constant amount of work per position, giving O(n) time and O(1) auxiliary space.

## Explanation of why the algorithm works

The first `write` positions contain exactly the nonzero items seen so far, in scan order. A zero adds nothing. A nonzero can be appended at or behind the current read index without touching unread input. The untouched suffix has precisely the number of positions needed for the zeros.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[0,1,0,3,12]` | `[1,3,12,0,0]` | Keep the relative order of nonzeros |
| `[0]` | `[0]` | One zero |
| `[1,2,3]` | `[1,2,3]` | No zeros |
| `[0,0,0]` | `[0,0,0]` | All zeros |
| `[-2,0,-1,0]` | `[-2,-1,0,0]` | Negative values also survive |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Sorting moves zeros but can reorder the nonzero values.
- Advancing past a shifted slot can skip a zero.
- Filling from the wrong boundary can erase a survivor.

## Interview follow-up questions

- **Could you minimize writes?** Skip writes for positions already in place and do not rewrite a suffix position if it is already zero.
- **Move any chosen value instead?** Use the same scan with a predicate that decides which entries to retain.

## Related practice problems

- [Remove Element](https://leetcode.com/problems/remove-element/) (Easy) compacts survivors of a predicate.
- [Sort Colors](https://leetcode.com/problems/sort-colors/) (Medium) separates three groups.

## Quick revision notes

- Scan left to right and write each nonzero once.
- Fill from the kept length to the end.
