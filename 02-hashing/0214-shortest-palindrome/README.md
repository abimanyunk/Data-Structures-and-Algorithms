# 214. Shortest Palindrome — Hard

[LeetCode problem](https://leetcode.com/problems/shortest-palindrome/)

## Beginner-friendly problem explanation

Make the input read the same forward and backward by adding letters only at the front. Add as few as possible. A prefix begins at the first character. If you can keep a long prefix as the center of the palindrome, only the leftover suffix needs a matching copy in front.

```text
input       a a c e c a a | a
            < palindrome >   suffix
prepend reverse(suffix): a + aacecaaa = aaacecaaa
```

## Prerequisite concepts

- A palindrome is unchanged when read backward.
- If a palindromic prefix ends at position p, the suffix after p must be mirrored in front.
- The KMP prefix table records the longest proper prefix that is also a suffix at each position. Proper means shorter than the whole portion.

## Progressive hints

1. What prefix of `abcd` is itself a palindrome?
2. If the rest is `bcd`, what exact text must be added?
3. Can a shared boundary of `s` and its reverse identify a palindromic prefix?
4. How can one delimiter keep a prefix match from crossing the join?

## Brute-force implementation with detailed comments

Check candidate prefix lengths from longest to shortest by comparing characters from both ends of each prefix. On the first match, reverse the leftover suffix and place it in front. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `abcd`, test `abcd`, `abc`, and `ab`: the first and last letters differ each time. The prefix `a` matches. Its leftover suffix is `bcd`, so prepend `dcb` and return `dcbabcd`. The optimized table finds the same length 1 by looking for a shared prefix and suffix of `abcd#dcba`.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–3 | Define the method and build the reversed input. |
| 4–7 | Try suffixes of the reversed text in decreasing length. If the original begins with one, the matching original prefix reads the same both ways. |
| 5–6 | Prepend the part of the reverse before that suffix, which mirrors the unmatched original suffix. |
| 8–11 | Finish the search. Returning reverse plus original is always a valid fallback and also handles the empty input. |

## Optimized implementation

Build `s + '#' + reverse(s)`, using `#` because the input contains only lowercase letters. Compute the prefix table. The last entry gives the longest prefix of `s` that matches a suffix of its reverse. Mirror only what is left over. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For length n, the baseline can compare up to n characters for each of n candidate lengths, giving O(n²) time. It needs O(n) space for the result construction. The original can also spend O(n²) time comparing and allocating suffix substrings, with O(n) peak live working space. The optimized table scans a string of length 2n+1. Each fallback lowers the match length, which can increase only once per position, so time and space are O(n).

## Explanation of why the algorithm works

If k letters are added with k < n, those letters are forced to mirror the original's last k letters. The remaining first n−k original letters must themselves be a palindrome. Thus minimizing k means maximizing that prefix length. A length-L suffix of reverse(s) is exactly the reverse of the length-L prefix of s. The delimiter appears once, so a proper common prefix and suffix cannot contain it. The final prefix-table match therefore finds the desired longest prefix.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"aacecaaa"` | `"aaacecaaa"` | A long palindromic prefix needs one addition |
| `"abcd"` | `"dcbabcd"` | Only the first letter can stay unmatched |
| `""` | `""` | Empty input |
| `"abba"` | `"abba"` | Already a palindrome |
| `"aabba"` | `"abbaabba"` | Partial repeated prefix |
| `"abb"` | `"bbabb"` | Characters may be added only at the front |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). The harness also checks every string over a and b up to length 10 by constructing and testing complete palindromes in increasing order of added length.

## Common beginner mistakes

- Choosing the longest palindrome anywhere can leave unmatched letters at both ends.
- Appending to the right does not satisfy the task.
- Omitting the delimiter can let a match extend beyond the original prefix.

## Interview follow-up questions

- **Add letters only at the end?** Find the longest palindromic suffix and append the reverse of the unmatched prefix.
- **What if `#` is legal input?** Choose an out-of-alphabet marker or represent characters as integer symbols with a distinct sentinel.

## Related practice problems

- [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) (Medium) looks for palindromes anywhere.
- [Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) (Easy) also supports KMP prefix-table practice.

## Quick revision notes

- Keep the longest palindromic prefix.
- Prepend the reverse of the unmatched suffix.
