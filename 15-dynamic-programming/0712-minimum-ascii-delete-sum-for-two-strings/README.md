# 712. Minimum ASCII Delete Sum for Two Strings — Medium

[LeetCode problem](https://leetcode.com/problems/minimum-ascii-delete-sum-for-two-strings/)

## Beginner-friendly problem explanation

Delete characters from either string until the remaining text is identical. Deleting a character costs its ASCII code. Minimize the total cost. Since order cannot change, the text kept in both strings must be a common subsequence.

```text
sea -> ea    delete 's' (115)
eat -> ea    delete 't' (116)
total = 231
```

## Prerequisite concepts

- A subsequence keeps existing order but may omit characters between kept positions.
- ASCII assigns numeric values to letters, so retaining two different letters can save different amounts.
- A table entry can describe two prefixes of different lengths.

## Progressive hints

1. If both current letters agree, can you keep them together?
2. If they differ, which one can be deleted first?
3. How much do you save by keeping a shared character in both strings?
4. Can one DP row replace the full table?

## Brute-force implementation with detailed comments

Recursively compare the next characters. When they differ, try deleting from either string and take the cheaper result. When one string has ended, delete every remaining character of the other. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `sea` and `eat`, the shared subsequence `ea` saves two copies of its ASCII weight. Delete only `s` and `t`, costing 115+116=231. The final table cell records that minimal cost.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Read both lengths and allocate a two-dimensional table of best shared ASCII weight. |
| 6–9 | If prefix endings match, add their shared character's weight to the previous diagonal. |
| 10–13 | Otherwise carry forward whichever shorter pair of prefixes keeps more weight. |
| 15–17 | Sum ASCII codes across both strings. |
| 19–21 | Subtract twice the shared weight because retained values are kept in both strings. |

## Optimized implementation

Compute deletion costs directly with a rolling row. An equal pair takes the diagonal cost unchanged. Otherwise choose between deleting from either prefix end. Store the old diagonal before overwriting a cell. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For lengths m and n, the uncached recursion can explore O(2^(m+n)) branches with O(m+n) stack. Both table methods fill O(mn) subproblems. The original uses O(mn) working space; the rolling row uses O(min(m,n)).

## Explanation of why the algorithm works

For two prefixes, if their final characters match, there is an optimal solution keeping them: using those last copies leaves at least the same room for earlier matches. If they differ, they cannot both be the final kept character, so one of them is deleted. The minimum of those deletion options, or the matching diagonal, gives the optimal state. Empty-prefix costs are exactly the sum of the other prefix.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"sea"`, `"eat"` | `231` | Delete s and t to keep ea |
| `"delete"`, `"leet"` | `403` | Not all equal letters can match in order |
| `"abc"`, `"abc"` | `0` | Already equal |
| `"a"`, `"b"` | `195` | No common letter |
| `"az"`, `"za"` | `194` | Prefer retaining costly z over cheap a |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Minimizing the number of deletions is not always the same as minimizing ASCII cost.
- Saving the diagonal after updating the current cell uses the wrong prefix.
- Initializing empty-prefix costs to zero would make free deletions possible.

## Interview follow-up questions

- **Return the remaining shared string?** Keep a full table or reconstruct choices with additional passes.
- **Use a custom deletion price?** Replace the character code by that price in each transition.

## Related practice problems

- [Delete Operation for Two Strings](https://leetcode.com/problems/delete-operation-for-two-strings/) (Medium) gives every deletion the same cost.
- [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) (Medium) maximizes common length instead of weight.

## Quick revision notes

- Matching ends can be kept together.
- Otherwise delete one end and add its code.
