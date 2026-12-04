# 643. Maximum Average Subarray I — Easy

[LeetCode problem](https://leetcode.com/problems/maximum-average-subarray-i/)

## Beginner-friendly problem explanation

Pick exactly k consecutive values with the largest average. A window is a stretch of adjacent positions. Since every allowed window contains the same number of values, the one with the largest sum also has the largest average.

```text
nums: [1  12  -5  -6  50  3]   k=4
       [-------]              sum=2
           [--------]         sum=51  <- best
               [---------]    sum=42
51 / 4 = 12.75
```

## Prerequisite concepts

- The average of k values is their sum divided by k.
- Sliding one position removes the former first item and adds one new last item.
- Convert to double before division to keep the fractional part.

## Progressive hints

1. How many windows of length k exist?
2. What is shared by two neighboring windows?
3. Why can you compare sums and divide only once?

## Brute-force implementation with detailed comments

For each start index, sum exactly k values from scratch. Record the largest total and divide it by k at the end. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For the illustrated input, the first window sums to 2. Slide by removing 1 and adding 50 to get 51. Slide again by removing 12 and adding 3 to get 42. So return 51/4 = 12.75.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–5 | Declare the method and add the first k values into the working sum. |
| 6 | Use the first real window sum as the initial maximum, so negative cases work. |
| 7–10 | Each later index brings in one new value. Remove `nums[i-k]` and update the maximum. |
| 11–13 | Convert the best sum to double before dividing, and return it. |

## Optimized implementation

Use a fixed-length sliding window. Initialize it once and update it by one addition and one subtraction for each new endpoint. The original already implements this linear approach. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

There are n−k+1 windows, each costing k additions for the baseline. Its time is O(k(n−k+1)). The optimized scan visits each value at most a constant number of times, so it takes O(n) time. Both keep O(1) auxiliary values.

## Explanation of why the algorithm works

The first sum is correct by direct computation. Every shift eliminates exactly one old value and introduces exactly one new value, maintaining the true sum. The scan tests every permitted window. Since dividing by the same positive k preserves order, the best sum yields the best average.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,12,-5,-6,50,3]`, `4` | `12.75` | Best window starts inside the array |
| `[5]`, `1` | `5` | A single value |
| `[-5,-2,-3]`, `2` | `-2.5` | Best average remains negative |
| `[1,2,3]`, `3` | `2` | Only one possible window |
| `[9,1,8]`, `1` | `9` | With width one use the maximum value |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Returning an integer division discards the fractional part.
- Initializing the best sum to zero fails when all windows are negative.
- Using `i-k+1` as the departing index removes the wrong value.

## Interview follow-up questions

- **Return the window itself?** Remember the start index each time the best sum improves.
- **What if the window can have different lengths?** Comparing sums is no longer sufficient; candidate lengths can affect which average wins.

## Related practice problems

- [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) (Medium) varies the window length.
- [Permutation in String](https://leetcode.com/problems/permutation-in-string/) (Medium) updates letter counts in a fixed window.

## Quick revision notes

- Keep length constant; remove left and add right.
- Divide the best window sum once.
