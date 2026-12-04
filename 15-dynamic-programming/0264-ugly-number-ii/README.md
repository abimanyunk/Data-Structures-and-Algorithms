# 264. Ugly Number II — Medium

[LeetCode problem](https://leetcode.com/problems/ugly-number-ii/)

## Beginner-friendly problem explanation

Find the n-th positive number whose prime factors are only 2, 3, and 5. The sequence starts at 1, which has no prime factors. A number like 12 is allowed because it is 2×2×3. A number like 14 is excluded because it also needs 7.

```text
generated so far:  [1, 2, 3, ...]
2 × sequence:       2  4  6 ...
3 × sequence:       3  6  9 ...
5 × sequence:       5 10 15 ...
                         6 appears in two streams but is one answer
```

## Prerequisite concepts

- A prime factorization writes a positive integer as products of primes.
- A min-heap can retrieve the smallest unchecked candidate.
- A pointer into a sorted stream says which item is next.

## Progressive hints

1. What numbers can you get by multiplying 1 by 2, 3, and 5?
2. If 6 is generated twice, how many times should it count?
3. Can three ordered streams give the next minimum without storing every candidate in a heap?

## Brute-force implementation with detailed comments

Enumerate all products `2^a × 3^b × 5^c` that fit in an int by trying the exponents in nested loops, then sort. Unique prime factorization means the same product cannot come from two different choices of exponent triple. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

After 1, the candidates are 2, 3, 5. Choose 2 and advance its stream to 4. Choose 3 and advance its stream to 6. Choose 4, then 5. When both the 2 and 3 streams offer 6, append it once and advance both.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–8 | Create the factor list, a min-heap, and a set for generated values. Add 1 to both structures. |
| 10–12 | Remove the smallest candidate exactly n times. |
| 13–18 | Multiply the current value by each allowed prime. Add a product only once using the set. |
| 19–23 | Return the last removed number. Long intermediates avoid overflow. |

## Optimized implementation

Store the generated sequence in order. Track one index for each multiplier. Append the smallest candidate and advance all streams that produced it. The heap and set from the accepted original are no longer needed. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

If the integer bound is U, the exponent loops try at most O(log³ U) combinations and sorting V valid products costs O(V log V) time and O(V) storage. The original inserts at most three candidates per extracted item, with expected constant-time set checks and O(log n) heap operations, so it uses O(n log n) time and O(n) space. The three-pointer version spends constant work per term, O(n) time and O(n) storage.

## Explanation of why the algorithm works

Every ugly number other than 1 is an earlier ugly number times at least one allowed prime. Therefore it occurs in a stream. Each stream is nondecreasing. Taking the smallest head visits the union in order, and advancing every matching stream ensures the next selection is strictly larger.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `1` | `1` | Count 1 as the first ugly number |
| `7` | `8` | Skip a prime not in the allowed set |
| `10` | `12` | Repeated representations such as 6 count once |
| `15` | `24` | Streams continue past 12 |
| `1690` | `2123366400` | Upper boundary requires safe intermediate arithmetic |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Moving only one stream when candidates tie produces repeated results.
- Skipping 1 shifts every requested index.
- An int multiplication can overflow even when the requested answer fits.

## Interview follow-up questions

- **More allowed primes?** Maintain more stream heads or use a heap to obtain their minimum efficiently.
- **How is n=1 handled?** The initialized first entry already answers the request.

## Related practice problems

- [Ugly Number](https://leetcode.com/problems/ugly-number/) (Easy) tests one candidate by removing allowed factors.
- [Super Ugly Number](https://leetcode.com/problems/super-ugly-number/) (Medium) generalizes the stream multipliers.

## Quick revision notes

- Start at 1. Merge the 2, 3, and 5 streams.
- Advance every pointer tied for the minimum.
