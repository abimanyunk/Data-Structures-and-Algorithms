# 67. Add Binary — Medium

[LeetCode problem](https://leetcode.com/problems/add-binary/)

## Beginner-friendly problem explanation

Add two numbers written with only digits 0 and 1. Return their sum in the same form. Work right to left like paper addition. In base two, a total of two is written as `10`, so `1 + 1` writes zero and carries one.

```text
  1 1
+   1   rightmost: 1+1=2, write 0 and carry 1
-----   next:      1+0+1=2, write 0 and carry 1
1 0 0   final:     write the remaining 1
```

## Prerequisite concepts

- The rightmost binary place is worth 1. The next places are worth 2, 4, and so on.
- `charAt(i) - '0'` changes a digit character into the integer 0 or 1.
- A column total splits into `total % 2` for the digit and `total / 2` for the carry.

## Progressive hints

1. What digit and carry come from 1+1?
2. What should a missing digit contribute when one string runs out?
3. Where can you store the rightmost output character if you set aside space for a possible extra digit?

## Brute-force implementation with detailed comments

Parse both binary strings as arbitrary-precision numbers and format the sum in base two. This is a short reference implementation. Primitive integer types cannot cover all supported string lengths. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `101 + 11`, the ones column gives 2, so write 0 and carry 1. The next column gives 2 again. The third is `1+0+1`, also 2. After the final carry, the answer is `1000`.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Create the output builder, point to the last character in each input, and start carry at zero. |
| 6–9 | While any input or carry remains, start the column total with carry and add available digits. The post-decrements move the indexes left. |
| 11–13 | Append the current output digit and compute the next carry. |
| 15–17 | Reverse the digits because they were produced from least significant to most significant. |

## Optimized implementation

Write the result directly into a character buffer from the end toward the beginning. Return only the portion filled. The original performs the same linear column arithmetic with a builder and a final reversal. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

If L is the larger input length, direct addition visits at most L+1 columns and creates an O(L) character buffer. Time and working storage are O(L). The baseline delegates parsing and formatting to BigInteger and still needs space proportional to the inputs and result; it does not rely on a machine-word limit.

## Explanation of why the algorithm works

An absent digit contributes zero. At each column, the remainder modulo two is the correct digit and the quotient is exactly the amount owed to the next place. Starting with no carry and finishing only when it clears accounts for the entire sum.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"11"`, `"1"` | `"100"` | Carry grows the result |
| `"1010"`, `"1011"` | `"10101"` | Carry crosses an interior column |
| `"0"`, `"0"` | `"0"` | Zero still needs one character |
| `"0"`, `"101"` | `"101"` | Unequal lengths and no extra leading zero |
| `"1111111111111111111111111111111111111111111111111111111111111111"`, `"1"` | `"10000000000000000000000000000000000000000000000000000000000000000"` | Carry is wider than a long |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Adding character codes without subtracting `'0'` gives the wrong total.
- Stopping when the shorter input ends drops higher digits.
- Forgetting the last carry turns `11 + 1` into `00`.

## Interview follow-up questions

- **How would you add base ten?** Split each total by ten instead of two.
- **Why does carry fit in one bit?** The largest column total is `1+1+1=3`.

## Related practice problems

- [Add Strings](https://leetcode.com/problems/add-strings/) (Easy) is decimal string addition.
- [Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) (Medium) stores the digits in linked nodes.

## Quick revision notes

- Align the right edges and scan left.
- Write `total % 2`; carry `total / 2`.
