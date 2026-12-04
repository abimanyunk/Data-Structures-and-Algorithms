# 762. Prime Number of Set Bits in Binary Representation — Easy

[LeetCode problem](https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/)

## Beginner-friendly problem explanation

For every integer from left through right, count its 1 digits in binary. Count the integers whose number of ones is a prime number. For example, 7 is `111`, with three 1 bits; it qualifies because 3 is prime.

```text
6  -> 0110 -> 2 -> yes
7  -> 0111 -> 3 -> yes
8  -> 1000 -> 1 -> no
9  -> 1001 -> 2 -> yes
10 -> 1010 -> 2 -> yes
```

## Prerequisite concepts

- A set bit is a binary digit equal to one.
- A prime number has exactly two positive divisors, so 0 and 1 are not prime.
- A mask can store yes/no flags at individual bit positions.

## Progressive hints

1. How would you count the characters in a binary string?
2. What possible bit counts can a positive int have?
3. Can you prepare primality answers for all those counts once?

## Brute-force implementation with detailed comments

Convert each integer to binary text, count its 1 characters, and test whether any divisor from 2 through the square root divides that count. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[6,10]`, the counts are `2,3,1,2,2`. Only the middle value 1 fails the prime test, so return 4.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–5 | Initialize the answer and iterate the inclusive interval. |
| 6–11 | Use Java's bit count, test it for prime, and accumulate qualifying numbers. |
| 14–17 | Reject set-bit counts of 0 or 1. |
| 18–25 | Trial-divide by candidate factors up to the square root. If none divide evenly, the count is prime. |
| 26 | Close the class. |

## Optimized implementation

Use the built-in count and check that count's position in a precomputed prime bit mask. The list of prime positions is fixed because a positive int has at most 31 set bits. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For R inputs and at most b visible bits each, the text baseline takes O(R(b+sqrt(b))) time and O(b) text space. The original uses built-in counting and trial division. With fixed 32-bit input both the original and mask approach take O(R) time, and the mask approach needs O(1) storage.

## Explanation of why the algorithm works

The built-in bit count gives exactly the number of binary ones. The mask has a one at exactly each prime index in the possible bit-count range. An unsigned shift to move that index into position zero followed by `& 1` therefore yields 1 exactly for qualifying inputs.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `6`, `10` | `4` | Mixed qualifying bit counts |
| `10`, `15` | `5` | Count endpoints too |
| `1`, `1` | `0` | One set bit is not prime |
| `7`, `7` | `1` | Three set bits are prime |
| `15`, `15` | `0` | Four set bits are composite |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Testing whether the original input is prime solves a different problem.
- Counting the number of binary digits includes zeros incorrectly.
- Stopping before right omits an inclusive endpoint.

## Interview follow-up questions

- **What for a 64-bit integer?** Extend the table and use `Long.bitCount`.
- **What if the interval is huge?** Count strings of binary digits with a target number of ones by prefix digit DP or combinatorics.

## Related practice problems

- [Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) (Easy) isolates population counting.
- [Counting Bits](https://leetcode.com/problems/counting-bits/) (Easy) counts bits for all numbers up to n.

## Quick revision notes

- Count binary ones, then check whether that count is prime.
- Remember that neither 0 nor 1 is prime.
