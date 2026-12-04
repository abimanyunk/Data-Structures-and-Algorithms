# 66. Plus One — Easy

[LeetCode problem](https://leetcode.com/problems/plus-one/)

## Beginner-friendly problem explanation

The input stores a whole number one decimal digit per slot, highest place first. Increase it by one and return the resulting digits. `[1,9,9]` stands for 199, so return `[2,0,0]`. The number can be much longer than a Java integer can hold.

```text
hundreds  tens  ones
    1       9     9    +1
    1       9     0    carry to tens
    1       0     0    carry to hundreds
    2       0     0    done
```

## Prerequisite concepts

- The rightmost digit is the ones place.
- A total of 10 writes zero in that place and carries one to the next place.
- A new Java int array starts filled with zeros.

## Progressive hints

1. Which slot gets the first +1?
2. What changes when that slot already contains 9?
3. What does the final answer look like if all digits are 9?

## Brute-force implementation with detailed comments

Build the number as decimal text and use BigInteger to add one. Convert the resulting text back into digits. This is a direct representation-based reference, though the optimized version can work in the supplied array. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

On `[1,9,9]`, the first 9 becomes 0 and the carry continues. The second 9 becomes 0 as well. Add one to 1 to obtain 2, then return `[2,0,0]` immediately.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–3 | Define the method and save the array length. |
| 4–8 | Walk from right to left. The first digit below 9 can absorb the one, so increment it and return. |
| 9–10 | A 9 turns to 0 and passes the carry left. |
| 11–15 | If the loop ends, create an array one slot larger, set its first digit to 1, and return it. |

## Optimized implementation

Add the carry directly to the decimal digits, starting at the end. The optimized implementation uses the same carry idea as the original and explains why a new array is needed only when every digit is 9. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The arithmetic scan may stop after one slot and visits at most n slots, so its worst case is O(n). It uses O(1) auxiliary space outside the returned array. The BigInteger baseline handles O(n) text and digit storage and incurs big-integer decimal conversion costs in addition to building and reading that text.

## Explanation of why the algorithm works

A suffix of nines becomes all zeros under the carry. As soon as a smaller digit absorbs the carry, all digits to the left stay unchanged. If every digit is nine, the carry occupies a new most significant place.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,2,3]` | `[1,2,4]` | Increment without carrying |
| `[1,9,9]` | `[2,0,0]` | Carry passes through several nines |
| `[9,9,9]` | `[1,0,0,0]` | Carry creates a new digit |
| `[0]` | `[1]` | Zero |
| `[8,9]` | `[9,0]` | Carry stops at a digit that becomes nine |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Starting from the left changes the wrong place.
- Returning the original array after every digit becomes zero loses the carry.
- Parsing the digits as an int can overflow.

## Interview follow-up questions

- **Add one in base b?** Replace 9 with b−1; every full digit rolls to zero.
- **Add a general number?** Sum each pair of digits with a carry instead of assuming the only possible increment is one.

## Related practice problems

- [Add Strings](https://leetcode.com/problems/add-strings/) (Easy) adds values beyond fixed-width integer limits.
- [Add Binary](https://leetcode.com/problems/add-binary/) (Medium) uses the same carry idea with base two.

## Quick revision notes

- Scan right to left. Roll over trailing nines.
- All nines need one extra place.
