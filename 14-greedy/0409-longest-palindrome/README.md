# 409. Longest Palindrome — Easy

[LeetCode problem](https://leetcode.com/problems/longest-palindrome/)

## Beginner-friendly problem explanation

Rearrange as many input letters as possible into a palindrome, a string that reads the same both ways. Return only its length. Uppercase and lowercase letters count as different characters. You can leave unused letters out.

```text
input counts: a:1 b:1 c:4 d:2
use pairs:    cc + d | center a | d + cc
one valid result: ccdadcc  (length 7)
```

## Prerequisite concepts

- A palindrome has equal letters at mirrored positions.
- A frequency of f contributes `2 * (f / 2)` paired letters using integer division.
- An odd-length palindrome can use one leftover character at its center.

## Progressive hints

1. What can you do with two equal letters?
2. Can more than one unpaired letter be used?
3. How could you count all pairs without building an actual palindrome?

## Brute-force implementation with detailed comments

Sort the characters so equal letters form runs. Take the largest even count from each run, then add one center if there was anything left. This obtains a count without building a palindrome string. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `abccccdd`, the c run provides four paired slots and the d run provides two. Both a and b are leftover singles. Use exactly one as the center, giving length 7.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Create a set of currently unpaired characters and initialize length. |
| 5–10 | If a character already has an unmatched copy, remove it from the set and count a completed pair. |
| 12–16 | Otherwise mark this occurrence as waiting for a partner. |
| 18–23 | Use one center if the set contains any unmatched character, then return length. |

## Optimized implementation

Count letters in a fixed frequency array. For each count, add its even contribution. If any letter has an odd count, add 1 for a center. The original also processes each letter once using a set. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

Sorting can take O(n log n) time and O(n) storage for the copied characters. Counting takes O(n+σ) time and O(σ) auxiliary space for alphabet size σ. Here σ is fixed. The original uses expected O(n) set work and O(σ) for its set, plus a copy made by `toCharArray`.

## Explanation of why the algorithm works

Every letter outside the center must be paired with an equal one. At most the largest even portion of each count can be used that way, and all pairs can coexist by placing one copy on each side. If a character remains, placing one leftover at the center reaches the only possible improvement.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"abccccdd"` | `7` | Several even groups and one odd center |
| `"a"` | `1` | One center |
| `"Aa"` | `1` | Uppercase and lowercase differ |
| `"aabb"` | `4` | Even result needs no center |
| `"abcdef"` | `1` | All counts are odd and no pairs exist |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Using one center per odd count overestimates the length.
- Lowercasing all characters changes the input rules.
- Searching contiguous substrings solves a different problem because rearrangement is allowed.

## Interview follow-up questions

- **Return one actual palindrome?** Build its left half from pairs, choose a center if available, and mirror the left half.
- **Must every letter be used?** Verify that at most one letter has an odd frequency.

## Related practice problems

- [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) (Easy) tests a fixed order.
- [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) (Medium) asks for a contiguous segment.

## Quick revision notes

- Use every available pair.
- At most one leftover letter can be the center.
