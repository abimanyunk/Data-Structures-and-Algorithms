# 179. Largest Number — Medium

[LeetCode problem](https://leetcode.com/problems/largest-number/)

## Beginner-friendly problem explanation

Arrange all the nonnegative numbers into one line and join their decimal text to form the largest possible number. You can reorder whole numbers but cannot rearrange digits inside one number. Return a string because the joined result can exceed any fixed-width integer.

```text
12 then 121 gives 12121
121 then 12 gives 12112
                    ^
12121 is larger, so place 12 before 121
```

## Prerequisite concepts

- A concatenation joins strings end to end.
- For equal-length decimal strings, the first differing digit decides which represents the larger number.
- A comparator tells the sort whether one pair of entries belongs before the other.

## Progressive hints

1. Does putting 30 before 3 make a larger number than putting 3 first?
2. How can you decide between two candidates using both possible orders?
3. What happens when the entire array is zero?

## Brute-force implementation with detailed comments

Insert each next number into an ordered list using pairwise comparisons of the two concatenations. Insertion sort makes the comparison visible and can take quadratic work. Enumerating all permutations would be much slower. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

On `[3,30,34,5,9]`, `330` beats `303`, so 3 precedes 30. `343` beats `334`, so 34 precedes 3. Likewise 5 precedes 34 and 9 precedes 5. Join `[9,5,34,3,30]` to get `9534330`.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–6 | Convert each input number into a string. |
| 7 | Sort by comparing `b+a` with `a+b` so the larger concatenation comes first. |
| 8–10 | If the first sorted token is zero, the inputs are all zero. Return the single-digit spelling. |
| 11–17 | Append sorted tokens to a builder, then return the complete text. |

## Optimized implementation

Sort using the same rule as the original and join the tokens once. The educational comparator reads the two virtual joins character by character, so comparisons do not need to allocate joined strings. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For n values and maximum token length d, the insertion baseline uses O(n²d) time. Sorting takes O(n log n) comparisons at O(d) each, then O(nd) work to convert and join. Token storage is O(nd) and sorting can use O(n) reference workspace. The optimized comparator uses O(1) working space per comparison.

## Explanation of why the algorithm works

In any full arrangement, swapping adjacent tokens changes only their joined segment. If `a+b` is smaller than `b+a`, switching them improves the full result. The comparison is consistent: for positive-length strings it orders their infinite repetitions, equivalently comparing the numbers represented by a repeated token with ratio `value/(10^length-1)`. Therefore a globally sorted order has no improving adjacent swap and maximizes the result.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[10,2]` | `"210"` | Numeric sorting gives the wrong order |
| `[3,30,34,5,9]` | `"9534330"` | Prefix relationship affects ordering |
| `[0,0]` | `"0"` | Collapse leading zeroes |
| `[12,121]` | `"12121"` | Two values share a prefix |
| `[8,88,888]` | `"888888"` | Equal concatenations can use either order |
| `[0,0,1]` | `"100"` | Zeros remain after a nonzero digit |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Sorting numbers by numeric value puts 30 before 3.
- Direct string sorting does not handle shared prefixes correctly.
- Converting the joined result to a number risks overflow.

## Interview follow-up questions

- **Why compare both concatenations?** They have equal length and represent exactly the two local arrangements.
- **What if the comparator returns zero?** The two concatenations are equal, so either order yields the same digits.

## Related practice problems

- [Reorder Data in Log Files](https://leetcode.com/problems/reorder-data-in-log-files/) (Medium) uses a custom string comparator.
- [Sort Colors](https://leetcode.com/problems/sort-colors/) (Medium) explores a different way to exploit restricted sorting inputs.

## Quick revision notes

- Choose order using `a+b` versus `b+a`.
- An all-zero input returns `"0"`.
