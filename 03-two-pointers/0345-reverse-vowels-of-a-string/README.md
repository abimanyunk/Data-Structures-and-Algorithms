# 345. Reverse Vowels of a String — Easy

[LeetCode problem](https://leetcode.com/problems/reverse-vowels-of-a-string/)

## Beginner-friendly problem explanation

Reverse only the vowels in the string. Letters a, e, i, o, and u count in either case. Leave consonants and punctuation exactly where they are. For `hello`, the vowel sequence `e,o` becomes `o,e`, producing `holle`.

```text
input:   h e l l o
           ^     ^
output:  h o l l e
```

## Prerequisite concepts

- A Java string is immutable; use a character array to perform swaps.
- A vowel test should recognize both lowercase and uppercase ASCII vowels.
- A pointer is an index used to scan the array.

## Progressive hints

1. Can you list the vowel characters in order?
2. If you replace every vowel with the next one from that list's end, what stays unchanged?
3. Could two pointers find both ends of the remaining vowels and swap them directly?

## Brute-force implementation with detailed comments

Collect the vowels first, then scan through the string and replace each vowel slot using the collected values in reverse order. This extra storage makes the two stages of the operation explicit. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

On `IceCreAm`, the vowel positions are 0, 2, 5, and 6: `I,e,e,A`. Swap positions 0 and 6. Then move past the consonants and swap the matching `e` values at 2 and 5. The result is `AceCreIm`.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 2–8 | The helper copies its input string into a new builder, swaps two character positions, and returns a new string. |
| 9–12 | Keep a result string and initialize the left and right scan indexes. |
| 14–21 | If both scanned characters are vowels, swap them in the result and move both indexes inward. |
| 22–29 | Otherwise move the index that points to a non-vowel. |
| 30–32 | Return the accumulated string. Testing vowel membership on the original input works because only vowel slots are changed. |

## Optimized implementation

Convert once to a character array. Keep both indexes moving inward, skipping non-vowels. Swap when both point to vowels, and convert the finished array back to a string. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The buffered baseline and two-pointer variant each scan O(n) characters and use O(n) working storage because Java strings are immutable. The two-pointer variant uses O(1) additional space once the character array exists. The original can rebuild an n-character string for each of O(n) swaps, taking O(n²) time in the worst case with O(n) peak live working storage.

## Explanation of why the algorithm works

The outermost unprocessed vowel positions should receive one another's values in reversed order. Passing over a non-vowel leaves the required slot unchanged. Each vowel swap fixes the next two positions in the reversed vowel sequence and never touches them again.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"hello"` | `"holle"` | Only the vowel positions change |
| `"IceCreAm"` | `"AceCreIm"` | Uppercase is part of the swapped character |
| `"rhythm"` | `"rhythm"` | No vowels |
| `"a"` | `"a"` | One vowel |
| `"aE!o"` | `"oE!a"` | Punctuation stays at its slot |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Reversing the entire string changes consonant positions.
- Lowercasing the whole result discards case.
- Remember to check pointer order while skipping consonants.

## Interview follow-up questions

- **What if the input is a mutable character array?** The pointer method can use O(1) auxiliary space.
- **Reverse only digits?** Substitute a digit predicate and keep the same swap logic.

## Related practice problems

- [Reverse String](https://leetcode.com/problems/reverse-string/) (Easy) uses the same pair swap with no filter.
- [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) (Easy) also skips irrelevant characters with two pointers.

## Quick revision notes

- Skip non-vowels at both ends.
- Swap vowel characters as they are, preserving case.
