# 744. Find Smallest Letter Greater Than Target — Easy

[LeetCode problem](https://leetcode.com/problems/find-smallest-letter-greater-than-target/)

## Beginner-friendly problem explanation

Find the first letter in a sorted array that comes strictly after the target letter. If no letter is greater, return the first letter of the array. This is like walking the alphabet around a circle for the wrap case.

```text
letters: c   f   j
target c -> f     equality does not count
target j -> c     wrap to the beginning
```

## Prerequisite concepts

- Sorted means smaller letters are before larger letters.
- A greater-than query excludes letters equal to the target.
- An upper bound is the first index whose value is strictly greater than the target.

## Progressive hints

1. Can you return on the first qualifying value during a scan?
2. After testing the middle letter, when can you discard the left half?
3. What does an insertion point equal to the array length mean?

## Brute-force implementation with detailed comments

Read the letters from left to right and return the first one greater than the target. If the scan finishes without a match, return the first letter. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[c,f,j]` with target c, index 1 holds f, so the desired index is at or before 1. Index 0 holds c, which is not greater, so the first possible index becomes 1. Return f.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Set the fallback to the first letter and mark that no larger letter has yet been found. |
| 6–11 | Scan until a letter is strictly greater, then keep it and switch the flag. |
| 12–15 | Check later values for an even smaller qualifying letter, although sorting already guarantees none is smaller. |
| 17–19 | Return the selected letter or the fallback. |

## Optimized implementation

Binary-search the range of possible indexes. When a middle value is at most the target, discard it and everything before it. Otherwise keep it as a possible answer and search earlier positions. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The linear baseline and original can read n letters, taking O(n) time. Binary search halves its remaining interval and takes O(log(n+1)) time. All variants use O(1) working variables.

## Explanation of why the algorithm works

Sorted order makes the condition `letters[i] > target` false for an initial prefix and true for any remaining suffix. The search keeps the boundary between those regions. A boundary at length means the true suffix is empty, so the promised wrap gives the first element.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"cfj"`, `"a"` | `"c"` | Target below the first value |
| `"cfj"`, `"c"` | `"f"` | Strictly greater skips equality |
| `"cfj"`, `"j"` | `"c"` | Wrap after the last value |
| `"cccfjj"`, `"f"` | `"j"` | Duplicate letters |
| `"aacc"`, `"z"` | `"a"` | Wrap when target exceeds all values |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Testing greater-or-equal returns the target itself.
- Returning letters[length] after wrapping reads out of bounds.
- Moving high to mid−1 in the half-open version can discard the best candidate.

## Interview follow-up questions

- **Need greater-or-equal instead?** Find the first position not less than the target.
- **How do repeated letters affect search?** Equal entries remain on the false side for a strict greater-than check.

## Related practice problems

- [Search Insert Position](https://leetcode.com/problems/search-insert-position/) (Easy) finds a related boundary.
- [Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) (Medium) uses paired bounds.

## Quick revision notes

- Find the first strictly greater letter.
- Wrap to index zero if the boundary is at length.
