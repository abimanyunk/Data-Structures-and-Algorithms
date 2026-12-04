# 592. Fraction Addition and Subtraction — Medium

[LeetCode problem](https://leetcode.com/problems/fraction-addition-and-subtraction/)

## Beginner-friendly problem explanation

Read a string of fractions joined by plus and minus signs. Calculate the exact sum and return it in reduced form `numerator/denominator`. Keep the denominator positive and print an integer with denominator 1. For example, `1/3−1/2` becomes `−1/6`.

```text
1/3 - 1/2
= 2/6 - 3/6
= -1/6
```

## Prerequisite concepts

- A denominator names the size of one piece. Fractions can be added only after their piece sizes match.
- Multiplying numerator and denominator by the same positive value does not change the fraction.
- The greatest common divisor (GCD) is the biggest integer dividing both sides. Divide both sides by it to reduce.

## Progressive hints

1. How can you make both terms use the same denominator?
2. How can the parser read a possible sign and all digits of one term?
3. Can you combine one term at a time rather than storing the whole expression's fractions?

## Brute-force implementation with detailed comments

Parse all fractions, multiply their denominators to obtain one common denominator, and scale every numerator to that base. Use arbitrary-precision integers to keep the product safe, then reduce once at the end. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `1/10+1/6+1/5`, start with 0/1. Adding 1/10 gives 1/10. Adding 1/6 gives 16/60, reduced to 4/15. Adding 1/5 gives 35/75, reduced to 7/15.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–12 | Count slash characters to find the fraction count. Allocate arrays for numerators, denominators, and signs. |
| 13–21 | Read the leading sign or assume plus, and initialize the parsing indexes. |
| 22–45 | At each fraction, read its sign if present, then accumulate digits before and after the slash. |
| 46–49 | Compute the least common multiple of all denominators with the GCD helper. |
| 50–57 | Scale signed numerators to that common denominator and add them. |
| 58–63 | Reduce the total and return the required string. |
| 64–69 | Use Euclid's recurrence: replace `(a,b)` by `(b,a%b)` until b is zero. |

## Optimized implementation

Parse one signed fraction at a time. Update the running numerator `a*d+b*c` and denominator `b*d` when adding `a/b` and `c/d`. Reduce after every step to keep intermediate values small. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

Both methods read L input characters. For f fractions, the optimized method does f Euclidean reductions, taking O(L+f log M) arithmetic steps for largest intermediate integer M, with O(1) working numeric variables. The original keeps O(f) arrays and also runs GCD calculations. The arbitrary-precision baseline stores f parsed pairs and works with a potentially larger product denominator.

## Explanation of why the algorithm works

The initial fraction 0/1 represents the sum of no terms. Each update expresses the old sum and next fraction using a shared denominator, then adds their signed numerators. Dividing by the GCD does not change the value. After processing every term, the accumulator is the exact reduced answer.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"-1/2+1/2"` | `"0/1"` | Cancellation |
| `"-1/2+1/2+1/3"` | `"1/3"` | Continue after a zero intermediate sum |
| `"1/3-1/2"` | `"-1/6"` | Negative result |
| `"5/3+1/3"` | `"2/1"` | An integer still has a denominator |
| `"10/7-1/7"` | `"9/7"` | Read multi-digit numerators |
| `"1/10+1/6+1/5"` | `"7/15"` | Shared denominator factors |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Adding the denominators directly gives the wrong piece size.
- Ignoring a leading minus changes the first term.
- Using floating-point arithmetic can round out the exact fraction.
- Reducing without taking the absolute numerator can produce a negative denominator.

## Interview follow-up questions

- **Why reduce after each addition?** It limits how quickly the accumulator's numerator and denominator grow.
- **Support multiplication too?** Multiply numerators and denominators, reduce, and decide how to handle precedence.

## Related practice problems

- [Add Strings](https://leetcode.com/problems/add-strings/) (Easy) also parses and computes without floating point.
- [Fraction to Recurring Decimal](https://leetcode.com/problems/fraction-to-recurring-decimal/) (Medium) handles exact fractional structure.

## Quick revision notes

- Use exact integer arithmetic.
- Track each sign, cross-multiply, and reduce by GCD.
