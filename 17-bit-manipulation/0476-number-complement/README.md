# 476. Number Complement — Easy

[LeetCode problem](https://leetcode.com/problems/number-complement/)

## Beginner-friendly problem explanation

Write the positive input in binary without leading zeros. Change each shown 1 into 0 and each shown 0 into 1, then read the result as an integer. For 5, binary `101` turns into `010`, which equals 2. Do not flip the leading zeros a Java int uses to store the number.

```text
number:     1 0 1  = 5
mask:       1 1 1
XOR:        0 1 0  = 2
```

## Prerequisite concepts

- Binary positions have weights 1, 2, 4, 8, and so on.
- XOR with 1 flips a bit. XOR with 0 leaves it alone.
- `Integer.highestOneBit` isolates the highest nonzero power-of-two position.

## Progressive hints

1. Can you flip the digits after converting the input to binary text?
2. What happens if you apply Java's bitwise NOT to the full int?
3. Which contiguous bits must a mask set to 1?

## Brute-force implementation with detailed comments

Convert the number to binary text. Append the opposite of each character to a builder, then parse the result as base two. This mirrors the statement directly. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For 10, the binary digits are `1010` and the highest bit is `1000`. One less is `0111`. OR them to get mask `1111`. XOR the mask with `1010` to get `0101`, which is 5.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Declare the method, convert the input to binary text, and initialize an empty output string. |
| 5–8 | Append 0 for each input 1, otherwise append 1. |
| 9–12 | Print the flipped text for debugging and parse it in base two. |
| 13 | The trailing comment runs no code. |

## Optimized implementation

Find the top set bit from the input. Combining that bit with the all-ones value immediately below it gives a mask covering exactly the input's displayed binary width. XOR the mask with the input. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For b significant bits, the builder baseline takes O(b) time and O(b) auxiliary space. The original repeatedly concatenates immutable strings, which can copy O(b²) characters. The optimized Java method performs a bounded number of machine-word operations and uses O(1) time and space for the 32-bit type.

## Explanation of why the algorithm works

The highest one bit is a power of two. Subtracting one sets every lower bit and clears that highest bit. OR restores it, setting exactly the positions to flip. XOR flips those positions only and leaves all leading zero positions unchanged.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `5` | `2` | Flip visible bits of 101 |
| `1` | `0` | One digit flips to zero |
| `8` | `7` | Power of two becomes all lower ones |
| `10` | `5` | Alternate bits |
| `2147483647` | `0` | All 31 visible bits are one |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Using `~num` flips the sign bit and every leading zero.
- A mask with only the highest bit set leaves the lower digits unchanged.
- Decimal parsing of the flipped digits gives a different number.

## Interview follow-up questions

- **If the input could be zero?** Define whether its visible spelling is `0`; if so, the answer is 1.
- **How do you flip a fixed-width register?** Use a mask of that width, not the significant width of this input.

## Related practice problems

- [Complement of Base 10 Integer](https://leetcode.com/problems/complement-of-base-10-integer/) (Easy) includes zero.
- [Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) (Easy) practices operations on binary digits.

## Quick revision notes

- Mask the visible bits only.
- XOR with ones to flip and zeros to preserve.
