# 650. 2 Keys Keyboard — Medium

[LeetCode problem](https://leetcode.com/problems/2-keys-keyboard/)

## Beginner-friendly problem explanation

The screen starts with one `A`. Copy All takes everything currently on the screen into the clipboard. Paste adds one copy of the clipboard without changing it. Find the fewest operations needed to end with exactly n copies of `A`.

```text
n = 6
A -> copy -> AA -> AAA       3 operations to triple
AAA -> copy -> AAAAAA       2 more operations to double
```

## Prerequisite concepts

- Between two copy operations, repeated pastes add the same saved screen size.
- One copy followed by f−1 pastes multiplies the current count by f at a cost of f operations.
- A prime factor cannot be split into factors greater than 1.

## Progressive hints

1. Once you copy x letters, what lengths can repeated pastes make?
2. Where could the last Copy All have happened before reaching n?
3. Can a block multiplying the size by a composite number be split into cheaper blocks?

## Brute-force implementation with detailed comments

The dynamic-programming baseline considers every earlier divisor as the screen size at the last copy. It adds that copy/paste block's cost to the best known cost for the earlier size. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For 12, use factors `2×2×3`. First grow 1 to 2 with two operations, then 2 to 4 with two more. Copy 4 and paste it twice to get 12 with three additional operations. Total: 7.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–5 | Return zero for the starting length one. Initialize the operation count. |
| 6–11 | Try factors from 2 upward. Each time the current factor divides n, add its cost and divide it out. |
| 12–15 | Move to a larger factor after exhausting this one's copies. |
| 16–18 | Return the accumulated factor sum. |

## Optimized implementation

Sum the prime factors with multiplicity, like the original, but stop trial division when the current divisor exceeds the remaining square root. If anything larger than 1 remains, it is prime and contributes its own value. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The divisor DP checks up to n earlier lengths for each of n targets, so time is O(n²) and storage is O(n). The original can try through n for a prime input, using O(n) time in that case and O(1) space. Testing divisors only through the remaining square root gives O(sqrt(n)) time and O(1) auxiliary space.

## Explanation of why the algorithm works

Ignore copy operations not followed by a paste. The remaining copy/paste groups multiply the screen by factors greater than one; their product must be n, and their costs sum to those factors. Splitting a composite factor a×b into two groups costs a+b, which is at most a×b for a,b≥2. Repeating this reduction proves the prime-factor sum is no worse than any feasible plan, and those prime-sized groups attain it.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `1` | `0` | The initial screen already has one A |
| `3` | `3` | One copy and two pastes |
| `9` | `6` | Two groups that each triple the count |
| `12` | `7` | Factors 2,2,3 |
| `13` | `13` | Prime count needs a single group |
| `1000` | `21` | Several repeated factors |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Copy All does not itself add any letters.
- Using each distinct factor once drops needed repeated multipliers.
- For a prime, stopping the factor loop at its square root still requires adding the prime remainder.

## Interview follow-up questions

- **Return the operation list?** For each prime f, output one copy followed by f−1 pastes.
- **If you could copy only part of the screen?** The multiplicative-group argument no longer describes all plans.

## Related practice problems

- [4 Keys Keyboard](https://leetcode.com/problems/4-keys-keyboard/) (Medium) optimizes output under a different set of operations.
- [Ugly Number II](https://leetcode.com/problems/ugly-number-ii/) (Medium) builds numbers from limited factors.

## Quick revision notes

- Each multiply-by-f block costs f operations.
- Split composite blocks and sum all prime factors.
