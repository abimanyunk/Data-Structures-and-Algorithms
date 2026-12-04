# 241. Different Ways to Add Parentheses — Medium

[LeetCode problem](https://leetcode.com/problems/different-ways-to-add-parentheses/)

## Beginner-friendly problem explanation

Add parentheses to group all of the operations in every possible way. Return the value from each grouping. Digits that make up the same number stay together, and operators and numbers stay in their input order. If two groupings give the same value, report both.

```text
2 - 1 - 1
(2 - 1) - 1  -> 0
 2 - (1 - 1) -> 2
```

## Prerequisite concepts

- A fully grouped expression has one final operation that combines its left and right parts.
- A recursive call solves the same question for a shorter substring.
- Memoization remembers an already-computed result for a subproblem.

## Progressive hints

1. Try both groupings for three numbers.
2. Which operator is evaluated last in each grouping?
3. For a chosen final operator, how many pairs can you make from the left and right result lists?
4. Where does the same substring get solved again?

## Brute-force implementation with detailed comments

Recursively try every operator as the last one. Evaluate both sides independently and combine all pairs. This repeats work when the same expression fragment occurs in several splits. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

In `2-1-1`, choosing the first minus leaves `1-1` on the right, giving `2-0=2`. Choosing the second minus leaves `2-1` on the left, giving `1-1=0`. Save both answers.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–5 | Import Java collection classes and allocate a list for this call's results. |
| 6–10 | Scan for each supported operator and recurse on its two substrings. |
| 11–19 | Try every left/right result pair and append the chosen arithmetic operation. |
| 20–23 | If no operator produced a result, parse the whole fragment as one number, then return the list. |

## Optimized implementation

Cache each fragment's result list in a map local to the public call. Reuse the entire list when a repeated fragment is needed, including any duplicate values. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

With k operators, the number of full groupings is the k-th Catalan number Ck. Writing the result alone takes Ω(Ck) work and storage. The baseline and original repeat subtree evaluations. Memoization computes at most O(k²) distinct substring ranges and materializes each one's result list once. A loose upper bound is O((k+1)³ Ck) time including string work and O((k+1)² Ck) cached values. Actual work depends on the sizes of the lists multiplied at each split.

## Explanation of why the algorithm works

A grouping fixes exactly one final operator. That operator divides the ordered tokens into a left and right fragment, each with its own grouping. Recursing on every final operator and taking every pair covers all grouping trees. Two trees may share a value, so a list is needed rather than a set.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"2-1-1"` | `[0,2]` | Subtraction depends on grouping |
| `"2*3-4*5"` | `[-34,-14,-10,-10,10]` | Keep duplicate results from different groupings |
| `"11"` | `[11]` | Read a multi-digit number |
| `"10+5*2"` | `[20,30]` | Every operator can be the final operation |
| `"1+2+3"` | `[6,6]` | Equal sums still have separate groupings |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Following usual operator precedence gives only one grouping.
- Splitting within a two-digit number changes the tokens.
- Putting results in a set loses duplicate outcomes.

## Interview follow-up questions

- **Return the groupings too?** Store each value beside its parenthesized string or a tree of choices.
- **How would division change the code?** Define the rounding and division-by-zero rules before combining child results.

## Related practice problems

- [Unique Binary Search Trees](https://leetcode.com/problems/unique-binary-search-trees/) (Medium) uses the same left/right split for Catalan counting.
- [Burst Balloons](https://leetcode.com/problems/burst-balloons/) (Hard) chooses the final action inside an interval.

## Quick revision notes

- Split on the operator performed last.
- Combine all pairs and preserve duplicates.
