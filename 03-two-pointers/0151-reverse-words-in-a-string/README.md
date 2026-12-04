# 151. Reverse Words in a String — Medium

[LeetCode problem](https://leetcode.com/problems/reverse-words-in-a-string/)

## Beginner-friendly problem explanation

Return the words in reverse order. A word is a run of non-space characters. The letters within each word stay in their original order. Put exactly one space between words in the result, with no spaces at its ends.

```text
input:   '  a good   example  '
words:      [a] [good] [example]
output:  'example good a'
```

## Prerequisite concepts

- A word's character range runs from its first non-space through its last non-space.
- A `StringBuilder` appends text without copying its whole prefix on each append.
- Java `==` compares references for strings. `.isEmpty()` checks that a string contains no characters.

## Progressive hints

1. How would you split the input into individual words?
2. What happens to leading, trailing, or consecutive spaces?
3. Can you read the words from right to left without splitting the whole input?

## Brute-force implementation with detailed comments

Trim the outer spaces, split on one or more spaces, then join the words in reverse with string concatenations. This is easy to trace, but each new concatenation copies the growing result. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

Start at the end of `"  a good   example  "`. Skip the trailing spaces, find `example`, and append it. Skip the next gap and append ` good`, then append ` a`. When the leading spaces are exhausted, return `example good a`.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Define the method and split on a single space. The trim call on line 3 is commented out. |
| 5–7 | Start output from the last token and visit earlier tokens in reverse. |
| 8–10 | Attempt to skip empty tokens and concatenate one space plus each kept token. Comparing with `!= ""` uses reference identity, so content checks are clearer and reliable. |
| 11–13 | Return the accumulated output and close the method. |

## Optimized implementation

Scan backward to identify each word's start and end. Append that slice in its original character order to a builder. Write a separator only when the builder already has a word. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

With n input characters, repeated concatenation can take O(n²) time in both the baseline and original. The backward scan and builder write at most n characters and take O(n) time. The builder uses O(n) working space for its output buffer; the scan itself uses O(1) indexes.

## Explanation of why the algorithm works

Scanning from the right encounters maximal non-space runs in exactly the output order. Appending each run from its start to its end keeps its letters intact. Separators are inserted between nonempty runs only, so the result has precisely the requested spacing.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"the sky is blue"` | `"blue is sky the"` | Reverse four words |
| `"  hello world  "` | `"world hello"` | Remove outer spaces |
| `"a good   example"` | `"example good a"` | Collapse inner spaces |
| `"  single  "` | `"single"` | One word needs no separating space |
| `"x  y    z "` | `"z y x"` | Different separator widths |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Reversing every character also reverses the letters of each word.
- Joining empty pieces introduces extra spaces.
- Comparing a string to `""` with `==` tests reference identity.

## Interview follow-up questions

- **Reverse in place in a mutable character buffer?** Reverse the entire content, reverse each word back, and compact spaces.
- **Would tabs count as separators?** Here the input uses spaces. For a broader contract, define which characters count as whitespace.

## Related practice problems

- [Reverse Words in a String III](https://leetcode.com/problems/reverse-words-in-a-string-iii/) (Easy) reverses characters within words instead.
- [Length of Last Word](https://leetcode.com/problems/length-of-last-word/) (Easy) uses the first backward word scan.

## Quick revision notes

- Find words from right to left; append their letters left to right.
- Add a space only between words.
