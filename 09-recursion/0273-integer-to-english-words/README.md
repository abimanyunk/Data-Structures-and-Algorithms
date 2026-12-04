# 273. Integer to English Words — Hard

[LeetCode problem](https://leetcode.com/problems/integer-to-english-words/)

## Beginner-friendly problem explanation

Spell a nonnegative integer in English. Say one group of up to three digits at a time, from largest to smallest. Add the appropriate scale, such as Thousand or Million, after a nonzero group. Skip zero groups, except that the number zero is `Zero`.

```text
1      | 000      | 010
Million  Thousand   Ones
One      skip       Ten   -> One Million Ten
```

## Prerequisite concepts

- A group of three digits has a value from 0 to 999.
- `% 1000` extracts the rightmost group and division by 1000 removes it.
- Numbers below 20 need individual words. At 20 and above, use tens and ones.

## Progressive hints

1. How would you say a value below 100?
2. Can a three-digit group use the same helper regardless of its scale?
3. When should the scale word be omitted?
4. How can a joiner guarantee one space between tokens?

## Brute-force implementation with detailed comments

Process four scale blocks from Billions down to Ones using integer division by 10⁹, 10⁶, 10³, and 1. Spell each nonzero block with the same helper. This direct baseline is already linear in the number of blocks. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For 1,000,010, the billions group is 0. The millions group is 1, which yields `One Million`. The thousands group is 0 and contributes nothing. The ones group is 10, so append `Ten`.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–7 | Handle zero, render the last three digits, and divide the remaining number by 1000. The scale-name array on line 5 is unused. |
| 8–18 | Extract the thousands, millions, and billions groups. Prefix their words and scale when they are nonzero. |
| 19–20 | Trim the trailing space and return the phrase. |
| 22–29 | Set up lookup arrays and emit a hundreds phrase for numbers of at least 100. |
| 30–40 | Reduce below 100, then choose a teen name or tens and ones as needed. |
| 41–43 | Return the group phrase. A zero group returns an empty string. |

## Optimized implementation

Read each three-digit block using one loop. Add group words from highest to lowest and use a joiner for spacing. Like the original, the work is bounded by the four scale groups of a signed int. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

With g scale groups, all approaches handle g parts; the original has separate code for each of four groups. The optimized method takes O(g) group work plus output construction proportional to the phrase length. With the fixed 32-bit limit, time and storage are O(1) relative to input magnitude. The lookup tables have fixed size.

## Explanation of why the algorithm works

Each decimal group is its value multiplied by the associated power of 1000. Spelling groups in descending order and adding their scale names names exactly those contributions. Within each group, the hundreds word and the remaining two-digit words account for that group's full value.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `0` | `"Zero"` | Zero is its own phrase |
| `123` | `"One Hundred Twenty Three"` | Hundreds and tens |
| `1010` | `"One Thousand Ten"` | Skip zero positions |
| `1000001` | `"One Million One"` | Skip an entire internal group |
| `1000010` | `"One Million Ten"` | Teens follow their special names |
| `2147483647` | `"Two Billion One Hundred Forty Seven Million Four Hundred Eighty Three Thousand Six Hundred Forty Seven"` | All supported scales |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Saying `Zero Thousand` for a skipped block.
- Spelling 11 as `Ten One`.
- Adding an extra space or a conjunction the prompt does not request.

## Interview follow-up questions

- **Support larger integers?** Add names for higher powers of 1000 and use a wider number or digit string.
- **What if negative numbers are allowed?** Define the sign word and avoid overflowing when taking the absolute value of the minimum integer.

## Related practice problems

- [Integer to Roman](https://leetcode.com/problems/integer-to-roman/) (Medium) also uses numeric place-value rules.
- [Excel Sheet Column Title](https://leetcode.com/problems/excel-sheet-column-title/) (Easy) practices quotient-and-remainder conversion.

## Quick revision notes

- Split into groups of three digits.
- Skip zero groups. Spell hundreds, teens, tens, and ones with lookup tables.
