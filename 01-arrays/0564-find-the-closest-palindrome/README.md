# 564. Find the Closest Palindrome — Hard

[LeetCode problem](https://leetcode.com/problems/find-the-closest-palindrome/)

## Beginner-friendly problem explanation

Find the closest different nonnegative integer whose decimal digits read the same in both directions. Closeness means the absolute difference. If two candidates are equally close, return the smaller one. The input and answer are strings because the input can have up to 18 digits.

```text
n = 1283
mirror 12 -> 1221   distance 62
mirror 13 -> 1331   distance 48  <- closer
```

## Prerequisite concepts

- A palindrome's left half, including the center digit on odd lengths, determines its right half.
- A prefix one smaller or one larger can create the nearest same-length alternative.
- Leaving the digit length leads to boundary candidates such as 99 or 101.

## Progressive hints

1. Could you test integers outward from the input in increasing distance?
2. Which left-half choices can produce the nearest shorter or greater same-length palindrome?
3. What happens when changing the prefix removes or adds a digit?
4. How can you compare candidates when distances tie?

## Brute-force implementation with detailed comments

Search outward from the number, testing the lower integer first at each distance, then the higher one. This directly encodes the tie rule. It can inspect far too many integers on large inputs, so it is only used as a teaching reference on small cases. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `100`, same-length candidates include 101 and 111. The all-nines shorter candidate is 99. Both 99 and 101 are one away, so choose 99.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–8 | Parse the number, handle the smallest inputs (including 11), then read its digit length and left prefix. |
| 10–16 | Build three mirrored-prefix candidates and two length-boundary candidates. |
| 17–29 | Skip the input itself, compare distances, and break ties toward the smaller candidate. |
| 32–39 | Build a mirror by appending the reversed prefix. Drop the center from the copied portion for an odd length. |
| 40–43 | Close the methods and class. The trailing submission link is a comment. |

## Optimized implementation

Use the same five-candidate idea as the original, with exact integer powers of ten and a check that a mirrored prefix still has the correct length. That length check avoids constructing a too-wide intermediate number. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

If the first palindrome is at distance D and the number has b digits, the direct search costs O(Db) time and O(b) working space. The candidate method constructs and compares a constant number of b-digit values. It takes O(b) time and O(b) string workspace. b is bounded by the input contract.

## Explanation of why the algorithm works

Within a fixed length, increasing the left prefix increases the palindrome. So the closest value at that length can come only from the input's prefix or the adjacent prefixes. If no suitable same-length value exists on one side, the nearest value of a different length is the largest shorter or smallest longer palindrome. The search over these candidates is complete.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"123"` | `"121"` | Mirror the prefix |
| `"1"` | `"0"` | Choose the smaller on an equal-distance tie |
| `"100"` | `"99"` | A shorter palindrome wins a tie |
| `"99"` | `"101"` | Answer crosses a digit boundary |
| `"1283"` | `"1331"` | Mirroring the next prefix beats mirroring the current one |
| `"111"` | `"101"` | Exclude the input itself |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). All variants are checked for every input from 1 through 2,000 against exhaustive candidate enumeration. The two prefix-based versions also run three large fixtures.

## Common beginner mistakes

- Returning the input when it is already palindromic.
- Ignoring the all-nines shorter candidate near a power of ten.
- Mirroring the center digit twice for odd lengths.
- Using string order for distances or numeric ties.

## Interview follow-up questions

- **Why test both length boundaries?** A prefix can carry or borrow across a power of ten, and the closest candidate can have a different digit count.
- **What if input is too wide for long?** Use exact arbitrary-precision arithmetic or compare digit strings with length-aware numeric rules.

## Related practice problems

- [Palindrome Number](https://leetcode.com/problems/palindrome-number/) (Easy) tests whether digits already mirror.
- [Shortest Palindrome](https://leetcode.com/problems/shortest-palindrome/) (Hard) constructs a mirror from a string prefix.

## Quick revision notes

- Mirror the current prefix and its two neighbors.
- Also check both digit boundaries and skip the input itself.
