# 453. Minimum Moves to Equal Array Elements — Medium

[LeetCode problem](https://leetcode.com/problems/minimum-moves-to-equal-array-elements/)

## Beginner-friendly problem explanation

In one move, increase every array entry except one by 1. Find the smallest number of moves that makes all values equal. The useful observation is that adding one to all but one creates the same differences as subtracting one from just the untouched value.

```text
actual move:  [1, 2, 3] -> [2, 3, 3]  (leave largest unchanged)
subtract 1 from all after the move:
relative view:[1, 2, 3] -> [1, 2, 2]  (decrease the largest only)
```

## Prerequisite concepts

- Adding the same amount to every entry preserves all pairwise differences.
- A minimum is the smallest current value.
- The difference `value−minimum` counts one element's required decreases in the relative view.

## Progressive hints

1. Can you express a move by changing the reference level?
2. If a relative move decreases one number, can the common target be above the initial minimum?
3. Which target needs the fewest decreases?

## Brute-force implementation with detailed comments

Simulate operations on a copy by finding the largest and smallest value each round, then increasing all entries except the chosen maximum. This follows the prompt literally but can perform many rounds. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[1,2,3]`, simulate relative decreases instead of changing the common offset: `[1,2,3] → [1,2,2] → [1,1,2] → [1,1,1]`. The three required decreases match `0+1+2=3`.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 2–8 | Declare the method and scan for the smallest array value. |
| 10–14 | Accumulate how far every value lies above that minimum. |
| 16–18 | Return the sum of these gaps. |

## Optimized implementation

Compute the sum and minimum in one pass, then subtract `length×minimum` from the sum. This is the same gap formula the original uses, expressed as an aggregate rather than a second scan. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

If the answer is M, literal simulation rescans n items per move, taking O(n(M+1)) time and O(n) space for a copy. Both gap formulas read n values a constant number of times and use O(1) auxiliary space, so the time is O(n).

## Explanation of why the algorithm works

After each actual move, subtracting 1 from all coordinates leaves the differences unchanged. That transforms the move into decreasing just the excluded position by 1. To make every position equal by decreases, the largest possible target is the initial minimum. Any lower target adds unnecessary decreases. Reaching that minimum takes exactly the sum of all gaps.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,2,3]` | `3` | Several different gaps to the minimum |
| `[1,1,1]` | `0` | Already equal |
| `[0,-1,-1]` | `1` | Negative values |
| `[7]` | `0` | One item |
| `[1,1,5]` | `4` | Repeated minimum |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Targeting the median assumes both increments and decrements of individual values are allowed.
- Taking only max−min ignores the work needed at other positions.
- A literal simulator with int values can overflow as it raises the common level.

## Interview follow-up questions

- **If you could increase or decrease one element instead?** Minimize the sum of absolute distances by choosing a median.
- **If every move increased just one item?** The best target would be the initial maximum.

## Related practice problems

- [Minimum Moves to Equal Array Elements II](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/) (Medium) uses both directions.
- [Minimum Operations to Make the Array Increasing](https://leetcode.com/problems/minimum-operations-to-make-the-array-increasing/) (Easy) also derives the minimum without simulating each increment.

## Quick revision notes

- Think in differences, not the rising common level.
- Sum the gaps above the minimum.
