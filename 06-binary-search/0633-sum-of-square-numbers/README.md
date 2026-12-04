# 633. Sum of Square Numbers — Medium

[LeetCode problem](https://leetcode.com/problems/sum-of-square-numbers/)

## Beginner-friendly problem explanation

Given a nonnegative integer c, decide whether it equals the sum of two squares of integers. Squaring a negative number produces the same result as squaring its positive counterpart, so look only at nonnegative candidates. Zero is allowed.

```text
c = 5
try 0² + 2² = 4  -> too small
try 1² + 2² = 5  -> yes
```

## Prerequisite concepts

- A perfect square is an integer multiplied by itself.
- Neither candidate exceeds `floor(sqrt(c))`.
- With nonnegative candidates, increasing one candidate increases or preserves its square.

## Progressive hints

1. For each possible a, what square must b provide?
2. If you start with the smallest a and largest b, which pointer should change when the sum is too large?
3. Why might a temporary pair sum need long even when the input is an int?

## Brute-force implementation with detailed comments

Try each possible first root. Subtract its square from c, take the integer part of the square root of what remains, and square that candidate back to confirm an exact match. This is the accepted original's method. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For c=3, start at `(0,1)`, whose sum is 1. Increase the first root, giving `(1,1)` and sum 2. Increase it again and the pointers cross. Return false.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–3 | Define the check and enumerate first roots from zero through the square-root limit. |
| 4–6 | Subtract the first square. Round the remaining square root down, then verify it by squaring. |
| 7–12 | Return true on the first match, or false when all first roots have been tested. |

## Optimized implementation

Use two roots as pointers, starting at zero and the largest allowed root. If their square sum is too small, increase the smaller one. If it is too large, decrease the larger one. Use long for the products. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

Both methods perform O(sqrt(c)+1) iterations for an int input and use O(1) auxiliary space. The baseline tests one square root per candidate; the pointer method computes the range limit once and then uses only arithmetic comparisons.

## Explanation of why the algorithm works

If the sum at `(a,b)` is too small, any pair with the same a and a smaller second root is also too small. Advancing a is safe. If the sum is too large, the same b with any larger first root is also too large, so decreasing b is safe. The search stays within ordered pairs because swapping the two roots does not change the sum.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `5` | `true` | 1² + 2² |
| `3` | `false` | No pair |
| `0` | `true` | Both numbers can be zero |
| `2` | `true` | Equal square values can be selected |
| `2147395600` | `true` | Large exact square |
| `2147483647` | `false` | Maximum signed int with safe sum comparisons |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Not trying zero excludes exact squares.
- Stopping at `left == right` misses sums of two equal squares.
- Calculating both squares into int and then adding can overflow.

## Interview follow-up questions

- **Return the two roots?** Return them when their sum equals c.
- **Can you check many small queries?** Precompute squares up to the maximum root and reuse that table.

## Related practice problems

- [Valid Perfect Square](https://leetcode.com/problems/valid-perfect-square/) (Easy) checks one square rather than two.
- [Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) (Medium) uses the same monotone pointer elimination.

## Quick revision notes

- Try only roots from 0 through sqrt(c).
- Move pointers according to whether the square sum is low or high.
