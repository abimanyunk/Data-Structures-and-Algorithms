# 396. Rotate Function — Medium

[LeetCode problem](https://leetcode.com/problems/rotate-function/)

## Beginner-friendly problem explanation

For each circular right rotation of the input, multiply every value by its index and add the products. Return the largest total from any rotation. A value at index 0 contributes zero. You only need to test each distinct rotation once.

```text
start:     [4, 3, 2, 6]    F = 0×4 + 1×3 + 2×2 + 3×6 = 25
right one: [6, 4, 3, 2]    F = 0×6 + 1×4 + 2×3 + 3×2 = 16
```

## Prerequisite concepts

- A circular rotation brings the last entry to the front.
- The weighted sum multiplies each value by its current index.
- During a right rotation, all weights increase by one except for the last value, which wraps.

## Progressive hints

1. Can you calculate the weighted sum for every starting position directly?
2. How does a right shift change the contribution of a value that doesn't wrap?
3. How much correction is needed for the one wrapping value?

## Brute-force implementation with detailed comments

For every shift, use modular indexing to read the rotated order and calculate the weighted sum from scratch. This does not need to copy the rotated array, but repeats all n multiplications for each shift. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[4,3,2,6]`, the total of the values is 15. Start from F=25. Wrap 6 to get `25+15−4×6=16`. Wrap 2 next to get 23, then wrap 3 to get 26. Return 26.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Initialize the total of all values, the current weighted score, and the input length. |
| 6–9 | In one scan, accumulate the ordinary sum and the score before rotation. |
| 11–16 | Start the maximum at the initial score, then update the score for each right shift using its wrapping value. |
| 18–21 | Return the best score from all positions. |

## Optimized implementation

Use the recurrence from the original. Add the array sum to account for advancing every weight, then subtract n times the wrapping value to account for its new weight of zero. The teaching version uses long for intermediate products. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The baseline recomputes n scores of n terms each, so it takes O(n²) time and O(1) auxiliary space. The recurrence computes the initial values in O(n) and each later score in O(1), for O(n) time and O(1) auxiliary space.

## Explanation of why the algorithm works

Imagine increasing every index by one, including the old last one. That increases the score by the sum of the input. The old last value would now have weight n, but the rotation gives it weight zero. Subtract n times that value to correct exactly this difference.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[4,3,2,6]` | `26` | Maximum occurs after one rotation |
| `[100]` | `0` | One value always has weight zero |
| `[-1,-2,-3]` | `-5` | The maximum itself may be negative |
| `[1,2]` | `2` | Consider the original order as well |
| `[0,0,0]` | `0` | All rotations tie |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Initializing the best to zero gives the wrong answer when all scores are negative.
- Using the current first value as the wrapper applies the recurrence to the wrong position.
- Mixing left and right rotations changes which item wraps.

## Interview follow-up questions

- **Return the best shift?** Save the rotation number whenever the maximum improves.
- **What if the weight were index squared?** Track extra aggregate terms to account for how squared weights change.

## Related practice problems

- [Rotate Array](https://leetcode.com/problems/rotate-array/) (Medium) performs the same circular movement explicitly.
- [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) (Medium) also avoids recalculating a full aggregate for each position.

## Quick revision notes

- Reuse each weighted sum to build the next.
- Add all values, then remove n times the last value.
