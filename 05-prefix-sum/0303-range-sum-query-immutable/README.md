# 303. Range Sum Query - Immutable — Easy

[LeetCode problem](https://leetcode.com/problems/range-sum-query-immutable/)

## Beginner-friendly problem explanation

Build an object from an array that will not change. Each query asks for the sum from `left` through `right`, including both endpoints. The same object can answer many queries. It helps to do some work once in the constructor instead of repeating it for each query.

```text
values:  -2   0   3  -5   2  -1
prefix: 0 -2  -2   1  -4  -2  -3
query [2,5]: prefix[6] - prefix[2] = -3 - (-2) = -1
```

## Prerequisite concepts

- A prefix sum is the sum of values from the start up to a boundary.
- If `prefix[i]` contains the first i numbers, `prefix[0]` is the empty sum 0.
- An inclusive range ending at `right` maps to the exclusive boundary `right+1`.

## Progressive hints

1. How would you sum one query with a loop?
2. Can you express a middle stretch as two prefixes subtracted?
3. What value can you put before the first entry to avoid a special case at left=0?

## Brute-force implementation with detailed comments

Store a copy of the original values. For each call to `sumRange`, walk from `left` to `right` and add each item. This avoids preparing a sum table, but overlapping queries repeat additions. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

With `[-2,0,3,-5,2,-1]`, the sum of the first six items is −3 and the sum of the first two is −2. To answer `[2,5]`, subtract the latter, leaving −1. Query `[0,2]` becomes `1-0=1`.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Declare `NumArray`, store a prefix array, and allocate one cell per input item. |
| 5–9 | Start with the first value, then accumulate each next value into a prefix through that index. |
| 11–14 | If the query starts at 0, the existing prefix through `right` is the answer. |
| 15–19 | Otherwise subtract the prefix through `left-1`. The trailing comment shows how the judge calls the class. |

## Optimized implementation

Store n+1 prefix entries with a leading zero. Then every query uses the same expression `prefix[right+1] - prefix[left]`. The original is equally fast, with different indexing. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The baseline copies n values and performs O(right−left+1) additions per query. Prefix construction uses O(n) time and O(n) storage in both faster versions. After construction, a query takes O(1) time.

## Explanation of why the algorithm works

The prefix through the requested right endpoint contains every value from the start through that endpoint. Removing the sum strictly before `left` cancels exactly the unwanted values. The argument works for negative values because ordinary addition and subtraction still cancel.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[-2,0,3,-5,2,-1]`, `0`, `2` | `1` | Range starts at first entry |
| `[-2,0,3,-5,2,-1]`, `2`, `5` | `-1` | Interior calculations include negative entries |
| `[-2,0,3,-5,2,-1]`, `0`, `5` | `-3` | Full range |
| `[4]`, `0`, `0` | `4` | Single element |
| `[5,-5,10]`, `1`, `1` | `-5` | An interior singleton |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). An extra check queries the same object three times after changing the caller's original array.

## Common beginner mistakes

- Subtracting the prefix through `left` excludes the first wanted value if your prefix uses inclusive indexes.
- Dropping a one-cell range treats a valid query as empty.
- Changing input values after building prefix sums would make those sums stale.

## Interview follow-up questions

- **What if values can change?** A Fenwick tree or segment tree supports updates and range sums without rebuilding the entire prefix.
- **What about 2D regions?** Build a 2D prefix table and use inclusion-exclusion.

## Related practice problems

- [Range Sum Query 2D - Immutable](https://leetcode.com/problems/range-sum-query-2d-immutable/) (Medium) adds a dimension.
- [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) (Medium) counts differences between earlier prefix sums.

## Quick revision notes

- Build once, query in constant time.
- A leading zero makes the formula uniform.
