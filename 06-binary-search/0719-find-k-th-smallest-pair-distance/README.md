# 719. Find K-th Smallest Pair Distance — Hard

[LeetCode problem](https://leetcode.com/problems/find-k-th-smallest-pair-distance/)

## Beginner-friendly problem explanation

A pair uses two different input positions. Its distance is the absolute difference of their values. Imagine sorting the distances of all pairs, retaining duplicates. Return the k-th smallest, with k starting at 1.

```text
nums: [1, 3, 1]
pairs: (0,1)=2, (0,2)=0, (1,2)=2
ordered distances: [0,2,2]
```

## Prerequisite concepts

- Sorting input values makes the distance from an earlier value to a later one nonnegative.
- For any bound d, the number of pairs at distance ≤d cannot decrease as d grows.
- Binary search can locate the first numeric bound that meets a condition.

## Progressive hints

1. Could you explicitly sort every pair's distance?
2. For a proposed bound, can you count eligible pairs without listing them?
3. When increasing the right index in a sorted array, can the left edge move backward?

## Brute-force implementation with detailed comments

Compute a distance for each distinct index pair, sort the distance array, and read position k−1. This directly implements the rank definition but needs quadratic storage. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[1,1,6]` and k=3, evaluating d=2 gives only the pair between the two ones, so the answer exceeds 2. Evaluating d=5 gives all three pairs. The smallest bound that reaches three is 5.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 2–8 | Import sorting, sort the input, and use zero and the difference between extreme values as search bounds. |
| 10–18 | Test the middle distance by counting all pairs within it. Keep the upper half if there are too few, or keep the middle and lower range otherwise. |
| 21–22 | Return the distance where the bounds converge. |
| 24–32 | For each right endpoint, advance the left boundary until its gap fits, then add all right−left eligible earlier positions. |
| 35–40 | Return the count and close the helpers. The trailing link is a comment. |

## Optimized implementation

Sort, then binary-search the smallest distance whose eligible-pair count reaches k. Count in one window scan per bound. The optimized version can stop counting early once it has enough pairs. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For n values, the explicit pair list has Θ(n²) entries and takes O(n² log(n+1)) sorting time and O(n²) space. With maximum gap W, the optimized and original versions sort in O(n log n) and spend O(n) per tested bound, for O(n log n+n log(W+1)) time. The scan uses constant working variables beyond sort workspace.

## Explanation of why the algorithm works

For a bound d and fixed right endpoint, if the leftmost eligible gap fits, every closer earlier position fits too. There are exactly `right-left` choices. Their total is monotone in d. The k-th distance is precisely the first bound with at least k pairs, so a lower-bound binary search finds it even when distances tie.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,3,1]`, `1` | `0` | Equal values at different positions give zero |
| `[1,1,1]`, `2` | `0` | Every pair has the same distance |
| `[1,6,1]`, `3` | `5` | Tied distances count separately |
| `[1,3,8]`, `2` | `5` | Middle rank |
| `[1,1000000]`, `1` | `999999` | Large answer range |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Using unique distances changes the rank.
- Counting the right position as its own partner overcounts.
- Testing exact count equals k can fail if many distances tie.

## Interview follow-up questions

- **Count exactly at distance d?** Subtract the count at d−1 from the count at d.
- **Why search distances instead of array indexes?** The predicate describes a numeric bound, including gaps not present in the array.

## Related practice problems

- [Kth Smallest Element in a Sorted Matrix](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/) (Medium) also searches by counting values below a bound.
- [Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) (Medium) uses monotonicity of sorted pairs.

## Quick revision notes

- Count all pairs with distance at most the guess.
- Find the first guess with count ≥k.
