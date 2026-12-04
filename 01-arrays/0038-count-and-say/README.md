# 38. Count and Say — Medium

[LeetCode problem](https://leetcode.com/problems/count-and-say/) · Strings · Consecutive runs

## Beginner-friendly problem explanation

Start with the string `"1"`. To make the next string, read the current one from left to right and describe each group of equal digits that touch. Say the count first and then the digit. For `"111221"`, say “three ones, two twos, one one.” That becomes `"312211"`. The final 1 starts its own group because the twos separate it from the first group.

```text
current:   [1 1 1] [2 2] [1]
count:         3      2    1
digit:         1      2    1
write:        "31"   "22" "11"  ->  "312211"
```

The input `n` is a term number from 1 through 30. Return the corresponding string.

## Prerequisite concepts

- A run is a maximal consecutive group of the same character. `"1221"` has the runs `"1"`, `"22"`, and `"1"`.
- Java strings cannot be changed in place. Joining a growing string to another piece repeatedly copies the prefix.
- A `StringBuilder` appends into a growing buffer. `append(3).append('1')` writes the text `"31"`.

## Progressive hints

1. What should the method return immediately when `n = 1`?
2. Where does the first run in `"111221"` end?
3. How can two positions tell you the length of a run?
4. When the current run is the last one, how can you make sure it is written?
5. Can you build the next string without repeatedly copying what you already wrote?

## Brute-force implementation with detailed comments

The [string-concatenation baseline](brute-force/Solution.java) finds each run and joins its count and digit onto a plain string. This expresses the rule directly and has no need for numeric parsing. As the answer grows, each join copies the prefix produced so far.

## Step-by-step dry run

To find term 5, start with term 1 and repeat the encoding four times.

| Current term | Runs | Pieces written | Next term |
|---|---|---|---|
| `1` | `1` | `11` | `11` |
| `11` | `11` | `21` | `21` |
| `21` | `2`, `1` | `12`, `11` | `1211` |
| `1211` | `1`, `2`, `11` | `11`, `12`, `21` | `111221` |

In the last step, the final run starts at index 2 and ends just before index 4. Its count is `4 - 2 = 2`, so append `"21"`.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–3 | Declare the method and store the first term in `res`. |
| 4–6 | Repeat the transformation `n - 1` times. Start a fresh builder and count the first character of the current run. |
| 7–9 | Starting at the second character, compare each digit with its neighbor to the left. A match makes the current run one longer. |
| 10–13 | When the digits differ, write the count and the previous digit. Restart the count for the new run. |
| 14–15 | After the scan, explicitly write the last run because there is no later character to trigger the write. |
| 16–17 | Save the completed next term and continue the outer loop. |
| 18–20 | Return the requested term and close the method and class. |

## Optimized implementation

The [Java builder implementation](optimized/Solution.java) finds the end of one run at a time and immediately appends its length and digit. This handles the last run the same way as every earlier run. Your accepted original already uses a builder. Both versions avoid repeatedly copying the unfinished next term.

## Time and space complexity derivation

Let `L_i` be the length of term `i`. One builder transformation scans `L_i` characters and writes `L_(i+1)` characters, taking `O(L_i + L_(i+1))` time. Add that work for each transformation from term 1 through term `n`. Each run of length `r` writes at most `r + 1` characters, so the output of any one transformation is at most twice its input length.

The baseline may copy increasingly long prefixes once per run. Its per-step worst-case bound is `O(L_i²)`, and the full bound is the sum of those step bounds. Both approaches hold at most a constant number of term-sized strings or buffers at once, which uses space linear in the largest term encountered, including the result.

## Explanation of why the algorithm works

At the start of each run scan, `start` points to the first unprocessed digit. Moving `end` while the digit matches finds exactly the first position outside that run. By definition, `end - start` is its count. Appending count then digit produces its encoding, and assigning `start = end` begins the next run with no overlap or gap. The transformation is therefore correct for one term. Starting with `"1"` and applying it `n - 1` times gives the required term.

## Edge cases and test cases

| n | Expected | What it checks |
|---:|---|---|
| 1 | `"1"` | Zero transformations |
| 2 | `"11"` | One run with one digit |
| 3 | `"21"` | One run with repeated digits |
| 4 | `"1211"` | Last one-character run is kept |
| 6 | `"312211"` | A digit in multiple separated runs |

The [examples](tests/cases.json) and [runner](tests/Test.java) also compare every allowed term with an independent regular-expression scan for consecutive runs.

## Common beginner mistakes

- Counting every occurrence of a digit across the whole string instead of grouping neighbors.
- Appending the digit before its count.
- Forgetting to emit the last run after a neighbor-based scan.
- Performing `n` transformations even though the starting string is already term 1.

## Interview follow-up questions

- **Can you use recursion?** Build term `n - 1` first and then encode it. An iterative loop avoids the extra recursion stack.
- **What if a run contains ten or more characters?** Append the full decimal count, as the builder does. One count can occupy several characters.
- **Is this encoding always shorter?** No. One-character runs output two characters each.

## Related practice problems

- [String Compression](https://leetcode.com/problems/string-compression/) (Medium) counts runs in place with a slightly different output rule.
- [Long Pressed Name](https://leetcode.com/problems/long-pressed-name/) (Easy) compares run lengths in two strings.

## Quick revision notes

- Start with the literal string `"1"`.
- Write count first, then digit, once for each group of neighbors.
- Use a builder and replace the current term after each full transformation.
