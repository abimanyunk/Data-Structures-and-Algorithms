# 494. Target Sum — Medium

[LeetCode problem](https://leetcode.com/problems/target-sum/)

## Beginner-friendly problem explanation

Put a plus or minus sign in front of each array entry. Count how many sign assignments produce the target. Identical values at different positions still give different assignments. Even `+0` and `-0` count as two choices.

```text
nums = [1,1,1], target = 1
-1 +1 +1 = 1
+1 -1 +1 = 1
+1 +1 -1 = 1    answer 3
```

## Prerequisite concepts

- If P is the sum of the plus group and N is the sum of the minus group, P−N is the target and P+N is the input total.
- Choosing the indexes in the plus group determines all signs.
- A counting DP entry can store how many subsets achieve a given sum.

## Progressive hints

1. How would you explore both sign choices for every item?
2. Can you solve the two group equations for P?
3. How would a zero value affect the number of ways to make a sum?

## Brute-force implementation with detailed comments

Recursively try plus and minus for every position. Once no numbers remain, count 1 if the accumulated signed sum matches the target and 0 otherwise. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For five ones and target 3, `(total + target)/2=(5+3)/2=4`. Choose four positions to receive plus. Each choice leaves a different last position with minus, so there are five valid assignments.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–6 | Find the midpoint and generate every signed sum in each half. |
| 7–8 | Count how often each right-half sum occurs. |
| 9–14 | For each left-half sum, add the count of matching right complements and return the total. |
| 17–20 | Start each half with a single zero sum. Save the list size before expanding one item. |
| 21–27 | For each old sum, append the plus result and replace the old position with the minus result. |

## Optimized implementation

Convert the sign condition to a subset count of `(total+target)/2`. Reject it if the target is out of range or the numerator is odd. Update the count table from high sums to low sums to use every position at most once. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The brute-force recursion explores 2^n assignments with O(n) stack space. The original generates two half lists, using expected O(2^ceil(n/2)) time and space with hash counting. For subset target P, the optimized table takes O(n(P+1)) time and O(P+1) space. The table is practical here because the input total is bounded.

## Explanation of why the algorithm works

Every sign assignment corresponds to one subset of plus positions, and solving the two sum equations gives the required subset sum. The DP adds the ways obtained by including the current position to the old ways that omit it. Backward updates keep those choices separate. For a zero, including and excluding both preserve the same sum, doubling its count as required.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,1,1,1,1]`, `3` | `5` | Each position is a distinct sign choice |
| `[1]`, `1` | `1` | One positive choice |
| `[0,0,1]`, `1` | `4` | Each zero doubles the count |
| `[1,2,3]`, `-2` | `1` | Negative target |
| `[1,2]`, `0` | `0` | Parity prevents the target |
| `[2]`, `-5` | `0` | Target outside reachable range |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Using a set of sums loses distinct assignments.
- Updating the table upward can reuse a positive value.
- Ignoring parity permits impossible subset targets.

## Interview follow-up questions

- **What if the input total is huge?** Use a sparse count map or the original half-sum method for small n.
- **Can you return one assignment?** Save a predecessor for each reachable state and reconstruct the chosen subset.

## Related practice problems

- [Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) (Medium) asks whether one sum is possible.
- [Last Stone Weight II](https://leetcode.com/problems/last-stone-weight-ii/) (Medium) minimizes the difference between two chosen groups.

## Quick revision notes

- Count plus subsets of `(total+target)/2`.
- Descending updates use each position once; zeros double counts.
