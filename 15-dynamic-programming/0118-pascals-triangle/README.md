# 118. Pascal’s Triangle — Easy

[LeetCode problem](https://leetcode.com/problems/pascals-triangle/)

## Beginner-friendly problem explanation

Build the requested number of rows of Pascal's Triangle. The top row contains a 1. Each new row is one item longer, has a 1 at each edge, and fills interior positions by adding the two values above them.

```text
        1
      1   1
    1   2   1
  1   3   3   1
      \   /      middle of next row = 3 + 3 = 6
```

## Prerequisite concepts

- List indexes start at zero, so row r has r+1 entries.
- For an interior index c, the parents in the previous row are `c-1` and `c`.
- The entry also counts ways to choose c items from r.

## Progressive hints

1. What are the first two rows?
2. What should happen at the edges when a parent would be missing?
3. What previous work can you reuse when building the next row?

## Brute-force implementation with detailed comments

The baseline calculates each entry independently using the binomial coefficient, the number of ways to choose `c` items from `r`. It uses integer multiplication and division rather than floating-point factorials. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

With previous row `[1,3,3,1]`, write the next row's left 1. Then add the adjacent pairs `1+3`, `3+3`, and `3+1`, producing 4, 6, and 4. Finish with a right 1.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Allocate the outer list of rows. |
| 5–9 | If a row is requested, create `[1]` and save it. |
| 11–16 | Start each later row with 1 and fetch its predecessor. |
| 18–23 | For each interior index, add the two parent entries and append the sum. |
| 24–30 | Append the final 1, save the row, and return all rows. |

## Optimized implementation

Build each row from the one stored just before it. This is the same recurrence the original uses. A single inner loop supplies a 1 at either edge and computes a sum at interior positions. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For n rows there are n(n+1)/2 output entries. The baseline can perform O(n) multiply/divide steps per entry, taking O(n³) time and O(1) auxiliary space beyond the rows. The recurrence does constant work per entry, giving O(n²) time and O(1) auxiliary space apart from the O(n²) result.

## Explanation of why the algorithm works

For an interior entry, split all ways to choose c items from r into choices that include the newest item and those that exclude it. These counts are the two parents in the previous row. At either edge there is only one way, so building rows in order produces all correct entries.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `1` | `[[1]]` | First row |
| `2` | `[[1],[1,1]]` | Second row has only edges |
| `3` | `[[1],[1,1],[1,2,1]]` | First interior cell |
| `5` | `[[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]` | Edges and several interior positions |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Using the current row as the source of an interior sum reads unfinished entries.
- Starting interior loops at zero makes `c-1` negative.
- Reusing and mutating one row object changes previously saved rows.

## Interview follow-up questions

- **Need only row r?** Store one row and update it right to left so both old parents are still available.
- **What limits much larger rows?** Coefficients grow quickly; use arbitrary-precision arithmetic if required.

## Related practice problems

- [Pascal's Triangle II](https://leetcode.com/problems/pascals-triangle-ii/) (Easy) asks for one row.
- [Unique Paths](https://leetcode.com/problems/unique-paths/) (Medium) uses the same add-two-predecessors recurrence on a grid.

## Quick revision notes

- Edges are 1; interiors are the sum of adjacent parents.
- Build and save rows in increasing order.
