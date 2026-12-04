# 567. Permutation in String — Medium

[LeetCode problem](https://leetcode.com/problems/permutation-in-string/)

## Beginner-friendly problem explanation

Return true if a contiguous stretch of `s2` is a rearrangement of every character in `s1`. A rearrangement preserves counts but may change order. For `s1="ab"`, both `ab` and `ba` are valid stretches. They need to be adjacent in the longer text.

```text
s1 = ab, s2 = eidbaooo
windows: ei -> id -> db -> ba
                           ^^ match
```

## Prerequisite concepts

- Two strings are permutations if their letter counts match.
- A fixed-size window adds one character and removes one when it shifts right.
- Lowercase letters map to indexes with `letter - 'a'`.

## Progressive hints

1. Why must the matching window have exactly the pattern's length?
2. Could sorting test one candidate window?
3. What changes in the 26 counts when you shift the window?

## Brute-force implementation with detailed comments

Sort `s1` once. Copy and sort every equal-length window of `s2`, then compare it with the sorted pattern. This checks the right property but recalculates each window. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `ab` in `eidbaooo`, start with `ei`. Slide to `id`, `db`, then `ba`, removing one old character and adding one new character at every step. The counts of `ba` have one a and one b, so return true.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–9 | Read both lengths and handle patterns that are too long or empty. |
| 11–19 | Count the pattern's letters and the text's first window. |
| 21–24 | Count how many of the 26 frequency entries already agree. |
| 26–37 | Before each slide, return if all agree. Add the incoming letter and adjust the match count if its frequency crosses equality. |
| 39–46 | Remove the outgoing letter and do the same adjustment. Check the last window after the loop. |
| 48–50 | Close the method and class. |

## Optimized implementation

Store count differences between the pattern and current window. Maintain how many difference entries are nonzero. Each slide changes only the two affected slots. The original uses the equivalent number of equal slots. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For pattern length m and text length n, sorting each window takes O((n−m+1)m log(m+1)) time with O(m) working storage. The rolling versions take O(n+m+σ) time and O(σ) space for alphabet size σ=26.

## Explanation of why the algorithm works

The difference table is initialized by adding all pattern letters and subtracting all letters of the first window. Removing the expired window letter adds its count back, and including the new letter subtracts its count. All entries are zero precisely when counts agree. Checking every fixed-length window therefore detects any permutation.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"ab"`, `"eidbaooo"` | `true` | A reversed order appears inside the text |
| `"ab"`, `"eidboaoo"` | `false` | Required letters never share a two-letter window |
| `"aab"`, `"xxaba"` | `true` | Match needs both copies of a |
| `"abc"`, `"ab"` | `false` | Text shorter than pattern |
| `"xyz"`, `"axyz"` | `true` | Final window is the match |
| `"a"`, `"aaa"` | `true` | Incoming and outgoing letters can be equal |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Using a set loses multiplicities, such as two a letters.
- Scanning a variable-length window answers a different problem.
- Forgetting the last window can miss the only valid match.

## Interview follow-up questions

- **Return every start index?** Record an index whenever the difference table is all zero.
- **Use a larger character alphabet?** Replace the array with a map of nonzero count differences.

## Related practice problems

- [Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/) (Medium) returns every matching window.
- [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) (Hard) uses a window whose size can change.

## Quick revision notes

- Match frequencies, not order.
- Slide at fixed length and update only the outgoing and incoming characters.
