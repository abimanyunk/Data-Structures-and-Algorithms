# 796. Rotate String — Easy

[LeetCode problem](https://leetcode.com/problems/rotate-string/)

## Beginner-friendly problem explanation

In one shift, move the first character to the end. Decide whether some number of shifts changes the first string into the goal, without inserting or deleting anything. For `abcde`, two shifts give `cdeab`.

```text
s doubled:  a b c d e a b c d e
goal:           c d e a b       <- a length-5 match
```

## Prerequisite concepts

- A rotation preserves the number and order of characters around a circle.
- Doubling the source puts every possible rotated spelling into a contiguous window.
- KMP records which prefix of a pattern also matches the end of the text processed so far.

## Progressive hints

1. How many different starting positions are possible?
2. What does a rotation look like when it wraps across the last character?
3. Can you search all doubled-string windows without restarting the comparison at each position?

## Brute-force implementation with detailed comments

Try each possible starting index and compare the goal's characters with the source using wrapped indexes. It checks rotation directly without allocating a doubled string. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

With `abcde`, start 0 spells `abcde`; start 1 spells `bcdea`; start 2 reads indexes 2, 3, 4, 0, 1 and spells `cdeab`. That is the target.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–2 | Declare the Boolean check. |
| 3 | Require equal lengths and test whether the doubled source contains the goal. Short-circuit evaluation skips the search if the lengths differ. |
| 4–5 | Close the method and class. |

## Optimized implementation

Use the same doubled-source observation, but search it with KMP for a guaranteed linear match. Build the goal's prefix table, then scan up to 2n source characters using modular indexes. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The direct baseline may compare n characters for each of n shifts, taking O(n²) time and O(1) auxiliary space. The original creates a doubled O(n)-size string and relies on Java's substring search implementation. KMP bounds work to O(n) time and O(n) prefix workspace.

## Explanation of why the algorithm works

Every shift starts at some source index and then consumes exactly n characters in circular order. That sequence appears in the doubled source starting at that index. Conversely, any length-n substring of the doubled source starts at a valid position modulo n and describes a rotation. Equal lengths are essential to this equivalence. KMP finds a substring match while retaining the longest still-valid matched prefix after a mismatch.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"abcde"`, `"cdeab"` | `true` | Rotation crosses the original end |
| `"abcde"`, `"abced"` | `false` | Same length, not a rotation |
| `"aaab"`, `"abaa"` | `true` | Repeated prefix and a valid shift |
| `"ab"`, `"aba"` | `false` | Different lengths |
| `"a"`, `"a"` | `true` | Zero shifts are allowed |
| `"aaab"`, `"aabb"` | `false` | Repeated letters do not guarantee a match |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Checking only equal character counts permits arbitrary rearrangements.
- Searching in `s+s` without comparing lengths accepts proper substrings.
- Resetting a partial match to zero every time can repeat earlier work.

## Interview follow-up questions

- **Return the shift count?** On the first match, its starting position modulo n is the left-shift count.
- **What if characters form Unicode graphemes?** Define rotation over grapheme units before building the matcher.

## Related practice problems

- [Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) (Easy) isolates substring matching.
- [Rotate Array](https://leetcode.com/problems/rotate-array/) (Medium) performs an actual shift.

## Quick revision notes

- Lengths must agree.
- Search the goal among circular windows, represented by a doubled source.
