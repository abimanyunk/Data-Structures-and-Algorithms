# 368. Largest Divisible Subset — Medium

[LeetCode problem](https://leetcode.com/problems/largest-divisible-subset/)

## Beginner-friendly problem explanation

Choose as many input numbers as possible so that every pair is divisible in one direction. The inputs are distinct positive integers. If more than one longest subset exists, any one is valid. In `[1,2,3]`, both `[1,2]` and `[1,3]` work, but 2 and 3 do not belong together.

```text
sorted chain: 1 -> 2 -> 4 -> 8
2%1=0, 4%2=0, 8%4=0
Adjacent divisibility implies divisibility across the chain.
```

## Prerequisite concepts

- `b % a == 0` means a divides b.
- Divisibility is transitive: if a divides b and b divides c, then a divides c.
- A predecessor index records which earlier number extended a best chain.

## Progressive hints

1. Once sorted, which direction can divisibility run?
2. If a later number is divisible by the last number of a valid chain, what about earlier chain members?
3. What best chain length should be stored for every possible endpoint?
4. How can you recover its actual members?

## Brute-force implementation with detailed comments

Sort a copy and try including or skipping each value. Include only when it can extend the current chain. Store a copy of the longest candidate found. This explores possible chains directly and can grow exponentially. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[1,2,3,9]`, lengths ending at 1, 2, 3, and 9 are `1,2,2,3`. Nine extends 3 rather than 2. Follow predecessor links `9→3→1` to recover a longest subset.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–8 | Sort the inputs, initialize each chain length to one and each predecessor to none, and start with the first endpoint. |
| 9–15 | Try all earlier values as possible predecessors. Update the current length and predecessor when divisibility holds and the chain gets longer. |
| 16–17 | Remember the endpoint of the best chain seen. |
| 18–25 | Walk backwards along predecessor indexes and return the corresponding values. Order is unrestricted. |

## Optimized implementation

Use a best-length array and a predecessor array on a sorted copy. For each pair of indexes, check whether the later value can extend the earlier endpoint. Reconstruct the result at the end. The accepted original already uses this quadratic strategy. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The exhaustive baseline may inspect O(2^n) subsets, with copying of up to n values on improvements and O(n) recursion and path storage. The DP checks n(n−1)/2 pairs, giving O(n²) time, which dominates sorting. The length and predecessor arrays use O(n) space, as does the optional input copy.

## Explanation of why the algorithm works

Any valid subset becomes a divisibility chain when sorted. In a chain ending at value v, any previous member on a best predecessor chain divides its final member, which divides v, so extension is safe. Trying every legal predecessor sees the best possible chain ending at each index. The largest endpoint length is therefore globally maximal.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,2,3]` | `[1,2]` | Either maximal pair is valid |
| `[1,2,4,8]` | `[1,2,4,8]` | Entire input is a valid chain |
| `[17]` | `[17]` | Singleton |
| `[3,5,7]` | `[3]` | No pair divides |
| `[8,4,2,1,9,72]` | `[1,2,4,8,72]` | Unsorted input with an optional competing value |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). The expected list gives the optimal size and one valid example. The checks accept another chain of that size when it uses distinct input values and satisfies divisibility.

## Common beginner mistakes

- Checking only the globally longest chain so far can miss a better chain with a different endpoint.
- Saving only the length makes actual subset reconstruction harder.
- Rejecting ties in tests can discard valid answers.

## Interview follow-up questions

- **What if zeros are allowed?** Define divisibility through zero explicitly before using remainder operations.
- **How do you return ascending order?** Reverse the list recovered from predecessor links.

## Related practice problems

- [Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) (Medium) uses a different chain condition.
- [Longest String Chain](https://leetcode.com/problems/longest-string-chain/) (Medium) also tracks predecessor relationships.

## Quick revision notes

- Sort, extend endpoints on divisibility, then follow predecessors.
- Transitivity makes one endpoint check sufficient.
