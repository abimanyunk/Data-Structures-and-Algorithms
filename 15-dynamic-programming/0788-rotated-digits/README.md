# 788. Rotated Digits — Medium

[LeetCode problem](https://leetcode.com/problems/rotated-digits/)

## Beginner-friendly problem explanation

Count the numbers from 1 through n whose digits all remain valid after turning each glyph 180 degrees and whose resulting value changes. The unchanged digits are 0, 1, and 8. The pairs 2↔5 and 6↔9 change. Digits 3, 4, and 7 invalidate a number.

```text
12 -> 15      valid and changed
18 -> 18      valid but unchanged
13 -> invalid  digit 3 does not rotate to a digit
```

## Prerequisite concepts

- Classify a digit as invalid, valid unchanged, or valid changed.
- A number qualifies only if all digits are valid and at least one changes.
- Digit DP chooses digits of candidate numbers while respecting a numeric bound.

## Progressive hints

1. Could you inspect each number's digits directly?
2. How does dividing by ten isolate a shorter prefix you may have classified already?
3. Can you count whole groups of valid prefixes without enumerating every number?

## Brute-force implementation with detailed comments

Loop from 1 through n. Read each number's digits, reject on an invalid one, and remember whether any valid digit changes. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For n=20, the good one-digit numbers are 2, 5, 6, and 9. With leading digit 1, qualifying numbers are 12, 15, 16, and 19. The final candidate 20 also qualifies because its 2 changes. Total: 9.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Allocate the classification table and initialize the count. |
| 6–15 | For single digits, assign 0 for invalid, 1 for unchanged, or 2 for changed. Count changed valid digits. |
| 16–21 | For larger values, read the saved prefix's classification and the last digit's classification. Two unchanged parts stay unchanged. |
| 22–27 | If both are valid and at least one changes, count the number; otherwise mark it invalid. |
| 28–33 | Return the accumulated answer. |

## Optimized implementation

Use digit DP over n's decimal digits. At each position, choose a valid glyph and track whether a digit has changed and whether the number is still at n's prefix. Leading zeros are neutral, so a shorter number can be represented with padding without changing its eligibility. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For n candidates with d digits at most, direct scanning takes O(nd) time and O(1) storage. The original classifies each number using one prefix lookup, O(n) time and space. Digit DP has O(d) states because changed and tight are Boolean, each considering at most ten digits. It uses O(d) time and O(d) stack and memo space with a fixed base.

## Explanation of why the algorithm works

The recursion considers every digit sequence padded to the width of n. The tight flag prevents ever exceeding n, and skipping disallowed digits ensures every generated number is valid. The changed flag is true exactly when at least one chosen digit changes. All-zero padding is never counted because it remains unchanged.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `1` | `0` | One remains the same |
| `2` | `1` | Two becomes five |
| `10` | `4` | One-digit changed values only |
| `20` | `9` | Changed tens or ones |
| `100` | `40` | Count all valid changed two-position patterns |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Counting 0, 1, and 8 alone as changed accepts unchanged numbers.
- Rejecting a number only when every digit is invalid misses the rule that one invalid digit is enough.
- Keeping the tight flag true after picking a smaller digit misses valid choices later.

## Interview follow-up questions

- **Exclude certain digits too?** Change the allowed-digit classification before counting.
- **Count a range [a,b]?** Subtract the prefix count through a−1 from the count through b.

## Related practice problems

- [Numbers At Most N Given Digit Set](https://leetcode.com/problems/numbers-at-most-n-given-digit-set/) (Hard) also counts allowed digits under a bound.
- [Count Numbers with Unique Digits](https://leetcode.com/problems/count-numbers-with-unique-digits/) (Medium) counts a different digit property.

## Quick revision notes

- Reject any 3, 4, or 7.
- Need at least one 2, 5, 6, or 9.
