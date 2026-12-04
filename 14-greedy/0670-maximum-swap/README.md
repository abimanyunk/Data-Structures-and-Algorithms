# 670. Maximum Swap — Medium

[LeetCode problem](https://leetcode.com/problems/maximum-swap/)

## Beginner-friendly problem explanation

Swap two digits at most once to make the largest possible number. A digit near the front has a greater place value than one near the end, so improving an early position usually matters most. If all swaps make the result smaller or unchanged, keep the input.

```text
1 9 9 3
^   ^      swap the first position with the rightmost 9
9 9 1 3
```

## Prerequisite concepts

- An earlier decimal position outweighs every later position taken together.
- A suffix contains all digits to the right of a chosen position.
- When several copies can move forward, sending the small digit farther right preserves earlier larger digits.

## Progressive hints

1. How could you compare every possible swap?
2. Which position should your first differing digit occupy?
3. If two copies of the greatest available digit remain, which copy should be exchanged?

## Brute-force implementation with detailed comments

Try every pair of digit positions, swap them, evaluate the number, then restore the digits before trying the next pair. Include the unchanged number as a candidate. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `1993`, position 0 can improve from 1 to 9. There are two 9s. Swapping with index 1 yields 9193. Swapping with index 2 yields 9913, so use index 2.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–5 | Turn the number into a mutable digit array and record its length. |
| 7–11 | Build a table of the last index of every digit. |
| 13–17 | Visit positions from the left. Try larger digits from 9 downward and check that their last occurrence is to the right. |
| 18–24 | Exchange the first usable pair and return immediately. |
| 25–29 | Return the input if no improvement is possible. |

## Optimized implementation

Scan from right to left and remember the greatest available digit's rightmost index. Record each possible improvement, overwriting it only when you find an earlier position. Perform the recorded swap at the end. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For d digits, the brute force tries O(d²) swaps and reads O(d) digits to evaluate each, taking O(d³) time. The suffix scan takes O(d) time. The original also takes O(d) time because it tests at most ten digits per position. Each version needs O(d) digit storage with O(1) additional indexes or a fixed-size table.

## Explanation of why the algorithm works

An improvement at the earliest possible position beats every swap that leaves that position unchanged. At that position choose the largest available digit. When it appears more than once, swapping the rightmost occurrence postpones the smaller original digit the longest, maximizing the remaining suffix.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `2736` | `7236` | Earliest improvable position |
| `9973` | `9973` | Already maximal |
| `98368` | `98863` | Best later digit can occur before the end |
| `1993` | `9913` | Use the rightmost copy of the larger digit |
| `0` | `0` | Single zero |
| `10909091` | `90909011` | Several equal rightmost candidates |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Swapping equal digits uses the move without improving anything.
- Picking the leftmost copy of the suffix maximum can produce a smaller result.
- Returning before finding the earliest improvable position may miss a higher-place gain.

## Interview follow-up questions

- **Exactly one swap required?** A repeated digit can preserve the value. If all digits are distinct and descending, the least damaging swap is of the last two.
- **More swaps allowed?** A single local choice may need reconsideration; define whether positions may be reused.

## Related practice problems

- [Largest Number](https://leetcode.com/problems/largest-number/) (Medium) compares concatenated digit order.
- [Next Permutation](https://leetcode.com/problems/next-permutation/) (Medium) improves a suffix under a different rule.

## Quick revision notes

- Improve the earliest possible position.
- Use the largest right-side digit, choosing its rightmost copy.
