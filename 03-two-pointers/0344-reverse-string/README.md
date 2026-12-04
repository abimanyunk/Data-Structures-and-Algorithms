# 344. Reverse String — Easy

[LeetCode problem](https://leetcode.com/problems/reverse-string/)

## Beginner-friendly problem explanation

Reverse the characters in an existing array. Change the array the caller provided. For `hello`, the old first `h` moves to the last slot and the old last `o` moves to the first slot. The middle character of an odd-length array stays where it is.

```text
h e l l o      swap outer pair -> o e l l h
  ^   ^        swap next pair  -> o l l e h
    ^          center stays
```

## Prerequisite concepts

- A character array can be changed in place, unlike a Java String.
- Index i maps to `length−1−i`.
- Save one side before overwriting it during a swap.

## Progressive hints

1. What position should the first character move to?
2. How do you swap that pair without losing either character?
3. What happens when the two pointers meet?

## Brute-force implementation with detailed comments

Copy the input characters, then write each copied character to its mirrored position in the original array. This is easy to reason about but uses an extra buffer. Only the in-place variant meets the constant-extra-space requirement. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `hello`, swap positions 0 and 4 to form `oellh`. Then swap positions 1 and 3 to form `olleh`. Stop when both indexes reach 2.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–3 | Declare the mutating method and initialize the two ends. |
| 4–8 | While the pointers are distinct and ordered, save the left character and swap the two characters. |
| 9–13 | Move both ends inward. Stop at the center or when the pointers cross. |

## Optimized implementation

The [two-pointer method](optimized/Solution.java) swaps the first and last unprocessed characters, then shrinks the remaining interval from both sides. It uses the same algorithm as the original. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

Copy-and-write takes O(n) time and O(n) extra storage. The in-place methods make floor(n/2) swaps, giving O(n) time and O(1) auxiliary space.

## Explanation of why the algorithm works

Swapping index i and `n−1−i` puts each character into its desired destination. The next pair is distinct from the previous one. Processing all opposite pairs leaves every character at its mirrored position; a middle character is its own mirror.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"hello"` | `"olleh"` | Reverse an odd-length word |
| `"Hannah"` | `"hannaH"` | Case stays attached to each character |
| `"a"` | `"a"` | Single character |
| `"ab"` | `"ba"` | Only one pair |
| `"abba"` | `"abba"` | Already symmetric |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Using `length` as the right index goes past the array.
- Continuing after the pointers cross reverses the work.
- Creating a new array without copying back leaves the caller's data unchanged.

## Interview follow-up questions

- **Reverse just a range?** Initialize the two pointers to that range's endpoints.
- **What if characters represent Unicode grapheme clusters?** Reverse the clusters, not the individual UTF-16 units.

## Related practice problems

- [Reverse Vowels of a String](https://leetcode.com/problems/reverse-vowels-of-a-string/) (Easy) swaps only selected character positions.
- [Rotate Array](https://leetcode.com/problems/rotate-array/) (Medium) builds a rotation out of reversals.

## Quick revision notes

- Swap opposite pairs and shrink the interval.
- Stop once `left >= right`.
