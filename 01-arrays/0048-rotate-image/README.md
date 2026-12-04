# 48. Rotate Image — Medium

[LeetCode problem](https://leetcode.com/problems/rotate-image/)

## Beginner-friendly problem explanation

Turn a square matrix one quarter-turn clockwise and store the result in the same matrix. The top-left entry moves to the top-right. The old first column becomes the new first row, read from bottom to top.

```text
original        transpose       reverse each row
1 2 3           1 4 7           7 4 1
4 5 6    ->     2 5 8    ->     8 5 2
7 8 9           3 6 9           9 6 3
```

## Prerequisite concepts

- Use zero-based coordinates `(row, column)`.
- Transposing swaps coordinates across the main diagonal.
- Swapping two cells needs a temporary variable so the first value survives the overwrite.

## Progressive hints

1. Where should the old bottom-left value land?
2. Write the destination of a general `(r, c)` using the side length.
3. Can swapping coordinates and reflecting the column perform that move?

## Brute-force implementation with detailed comments

First place each input cell into its destination in a fresh square buffer. Copy the buffer back when all reads are finished. This is a teaching baseline with extra storage. The problem asks for the in-place approach. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For the illustrated 3×3 input, swap `(0,1)` with `(1,0)`, `(0,2)` with `(2,0)`, and `(1,2)` with `(2,1)`. The first row becomes `[1,4,7]`. Its reversal gives `[7,4,1]`, and repeating that step on the other rows finishes the turn.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–3 | Start the method. `n` is the side length and `k` is the last index. |
| 4–5 | Walk each square ring and start one four-cell cycle per top-edge slot before the corner. |
| 6–7 | Save the top value before replacing it with the left value. |
| 8–10 | Move bottom to left, right to bottom, and the saved top to right. |
| 11–13 | Close the loops and method. An odd-sized center never enters a cycle. |

## Optimized implementation

Transpose across the main diagonal, touching only entries above it, then reverse every row. Both passes swap cells directly in the input. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The buffered approach visits all n² cells twice and stores n² cells. The optimized passes touch at most a constant multiple of n² cells, so both take O(n²) time. The two in-place variants use O(1) auxiliary space.

## Explanation of why the algorithm works

Transpose maps `(r,c)` to `(c,r)`. Reversing the destination row maps `(c,r)` to `(c,n-1-r)`, exactly the clockwise destination. Each pass is a permutation, so no input cell is lost.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[[1,2,3],[4,5,6],[7,8,9]]` | `[[7,4,1],[8,5,2],[9,6,3]]` | Odd side length leaves the center fixed |
| `[[1,2],[3,4]]` | `[[3,1],[4,2]]` | Four cells form one cycle |
| `[[7]]` | `[[7]]` | A single cell stays in place |
| `[[1,2,3,4],[5,6,7,8],[9,10,11,12],[13,14,15,16]]` | `[[13,9,5,1],[14,10,6,2],[15,11,7,3],[16,12,8,4]]` | Both an outer ring and an inner ring move |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Traversing both halves of the diagonal swaps each pair back.
- Reversing columns after transposing rotates the other direction.
- Assigning four values in a cycle without saving one loses a value.

## Interview follow-up questions

- **Counterclockwise?** Transpose, then reverse the order of rows.
- **Rectangular input?** The shape changes from m×n to n×m, so the same square swapping routine does not apply.

## Related practice problems

- [Transpose Matrix](https://leetcode.com/problems/transpose-matrix/) (Easy) isolates the first transformation.
- [Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) (Medium) practices tracing matrix boundaries.

## Quick revision notes

- Clockwise destination: `(r,c) → (c,n-1-r)`.
- Transpose once, then reverse each row.
