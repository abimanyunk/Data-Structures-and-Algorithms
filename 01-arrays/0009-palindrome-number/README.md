# 9. Palindrome Number — Easy

[LeetCode problem](https://leetcode.com/problems/palindrome-number/) · Decimal digits

## Beginner-friendly problem explanation

A palindrome reads the same from both directions. The decimal digits of `1221` match when read backwards, so return `true`. Return `false` for `1231` because the inner pair is `2` and `3`. Negative numbers fail because the minus sign is at only one end. Zero and all positive single-digit numbers pass.

```text
digits:   1   2   2   1
          |   +---+   |   inner digits match
          +-----------+   outer digits match
```

The input is a signed 32-bit integer. A reversed decimal value can be too large to store in that same type, even when the original fits.

## Prerequisite concepts

- `1221 % 10` extracts its last digit, 1.
- Integer division `1221 / 10` discards that digit and leaves 122.
- Multiplying a number by 10 makes room for one new digit. `12 * 10 + 3` appends 3 to make 123.
- For two Java strings, `equals` compares their characters. `==` tests whether the references point to the same object.

## Progressive hints

1. Try writing `12321` forwards and backwards. Do you need to compare the middle digit to anything?
2. One direct approach is to reverse all its digits as text. How could you compare the two results?
3. To avoid text, how would you remove the last decimal digit using arithmetic?
4. Imagine moving digits from the right into a reversed number. When has that reversed part reached the middle?
5. For an odd number of digits, decide which digit to ignore when comparing the halves.

## Brute-force implementation with detailed comments

The [full-string reversal](brute-force/Solution.java) converts the input to decimal text, reverses every digit, and compares both strings. It rejects negatives before conversion. This direct approach is already linear in the number of digits. It does the work of constructing the entire reverse and needs room for both digit sequences.

## Step-by-step dry run

Try the arithmetic approach on `12321`. Start with every digit in `remaining` and zero in the reversed suffix.

| Step | Digit moved | Remaining prefix | Reversed suffix |
|---|---:|---:|---:|
| Start | — | 12321 | 0 |
| 1 | 1 | 1232 | 1 |
| 2 | 2 | 123 | 12 |
| 3 | 3 | 12 | 123 |

At step 3, the remaining prefix is no larger than the reversed suffix. Drop the center digit from the suffix with `123 / 10`. Both sides now equal 12, so the input is a palindrome.

## Original accepted code, unchanged

See the [exact Java submission](original/Solution.java) and [submission metadata](metadata.json).

## Line-by-line explanation of your code

| Line | What it does |
|---|---|
| 1–2 | Defines the judge's class and a method returning a boolean for one integer. |
| 3 | Starts the reversed value at zero and saves the input in `res` because the loop will change `x`. |
| 4–5 | Returns false immediately for negative input. |
| 6–7 | Enters the reversal loop while there are positive digits left to process. |
| 8 | Appends the last digit of `x` to the running reverse. |
| 9 | Removes that digit from `x`. |
| 10 | Finishes one iteration and goes back to the loop condition. |
| 12–13 | Returns true when the reversed result equals the saved input. |
| 14 | Returns false when the values differ. |
| 15–16 | Closes the method and class. |

The original computes the entire reverse in a Java `int`. That intermediate value can wrap. The half-reversal implementation avoids storing the full reverse.

## Optimized implementation

The [half-reversal implementation](optimized/Solution.java) works directly on decimal digits. Reject nonzero numbers ending in zero because a matching leading zero is impossible in usual decimal notation. Move one digit at a time from the input into the reversed suffix until the prefix is no larger.

For an even-length match such as `1221`, both halves are 12 and the first comparison succeeds. For an odd-length match, the reversed suffix includes the middle digit, which is discarded by division by 10. The optimization reduces working space compared with string reversal and avoids full numerical reversal.

## Time and space complexity derivation

Let `d` be the count of decimal digits. Converting, reversing, and comparing strings each take at most linear work in `d`, giving `O(d)` time and `O(d)` extra space. The original removes one digit per loop, also giving `O(d)` time, with constant working space.

The optimized variant reverses roughly half the digits. A nonmatching even-length input may take one extra move before its remaining prefix becomes smaller. The asymptotic time is still `O(d)`, or `O(log x)` for positive `x > 1`, and the few integer variables use `O(1)` extra space.

## Explanation of why the algorithm works

After each move, the remaining value holds the unprocessed prefix and the reversed value holds the processed suffix in reversed digit order. Moving one more digit preserves that relationship: the rightmost prefix digit is removed and appended to the reversed suffix.

Once trailing-zero inputs are ruled out, the reversed suffix gains a digit at each move. Before the middle it has fewer digits than the prefix and the loop continues. At the middle, an even-length palindrome has equal halves, so it stops and succeeds. An odd-length palindrome moves the center digit to the suffix and succeeds when that digit is discarded. Any successful comparison aligns the left and right digits in mirror order. If an even-length mismatch causes an extra iteration, the digit counts differ by two and neither comparison can succeed.

## Edge cases and test cases

| Input | Expected | Why it matters |
|---:|---|---|
| 0 | true | The trailing-zero check must allow zero. |
| −121 | false | The sign breaks symmetry. |
| 121 | true | Skip the middle digit. |
| 1001 | true | The two inner zeros count as digits. |
| 1231 | false | Matching outer digits are insufficient. |
| 10 | false | No leading zero to match the trailing one. |
| 2147447412 | true | A palindrome near the positive integer limit. |
| 2147483647 | false | A full arithmetic reverse exceeds the integer limit. |

See [test cases](tests/cases.json) and the [Java harness](tests/Test.java). The harness checks boundary examples, every input from −5,000 through 50,000, and a reproducible sample of 10,000 nonnegative inputs against direct character comparisons.

## Common beginner mistakes

- Rejecting every number ending in zero also rejects zero itself.
- Comparing both halves without discarding the center rejects odd-length palindromes.
- Using `Math.abs(x)` causes negative palindromes to look positive, and the smallest signed integer has no positive `int` equivalent.
- Reversing all digits numerically before considering whether the result fits the type.

## Interview follow-up questions

- Can you solve the problem without converting to text? Reverse part of the input using division and remainder, then compare the mirrored halves.
- Would `long` fix full reversal? It can hold the reverse of a 32-bit input. The same overflow concern returns if the input itself can be a full-width `long`.
- What if digits are in base 2? Replace division and remainder by 10 with operations using base 2, and define the treatment of signs and leading zeros.

## Related practice problems

- [7. Reverse Integer](https://leetcode.com/problems/reverse-integer/) (Medium) asks for full reversal and makes overflow handling part of the output rule.
- [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) (Easy) compares characters from opposite ends and skips punctuation.
- [234. Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/) (Easy) combines finding the middle with reversing half a linked list.

## Quick revision notes

- Negative inputs fail. Zero passes. Other inputs ending in zero fail.
- Move the last digit with remainder by 10, then remove it with integer division.
- Compare the prefix with the reversed suffix, or with the suffix divided by 10 for an odd-length match.
- Half reversal keeps constant working space and avoids reversing a full-width integer.
