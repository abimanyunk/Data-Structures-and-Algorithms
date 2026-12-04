# 85. Maximal Rectangle — Hard

[LeetCode problem](https://leetcode.com/problems/maximal-rectangle/)

## Beginner-friendly problem explanation

Find the largest axis-aligned rectangle filled entirely with `'1'` cells. Return its area, the number of cells it covers. Other ones outside the box do not matter. The rectangle may be one cell thick.

```text
matrix     heights ending at bottom row
1 0 1
1 1 1         3 2 3
1 1 1
              width 3 × height 2 = 6
```

## Prerequisite concepts

- A histogram stores one bar height per column. Here the height is the number of consecutive ones ending at the current row.
- A rectangle across several bars is limited by their shortest bar.
- A stack stores indexes with recent candidates at the top. A shorter bar can close rectangles that used taller bars.

## Progressive hints

1. Could you inspect every pair of opposite corners?
2. For a fixed bottom row, how can you describe how many ones extend upward?
3. At which new height do you know a taller bar cannot extend right anymore?
4. How can a final zero force you to finish any rectangles reaching the right edge?

## Brute-force implementation with detailed comments

Build a two-dimensional count of zeros for prefixes. Enumerate every rectangle by its top, bottom, left, and right bounds, and test in constant time whether the rectangle contains a zero. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For the diagram, row heights become `[1,0,1]`, then `[2,1,2]`, then `[3,2,3]`. On the final row the bar of height 2 can extend across all three columns, giving area 6. Height 3 can only extend one column on either side of that shorter bar, giving area 3.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–16 | Handle an empty matrix, size a work grid, and convert each character to numeric 0 or 1. |
| 18–25 | Accumulate the width of the consecutive run ending at each cell. |
| 27–34 | Try each cell as a right boundary at some starting row. Skip width zero. |
| 35–41 | Extend downward while this column stays occupied, maintaining the minimum width and updating the maximum area. |
| 43–51 | Perform the analogous upward scan. Downward scans from all start rows already cover the same vertical intervals. |
| 53–55 | Return the maximum area. |

## Optimized implementation

Update consecutive-one heights on each row, then solve the largest rectangle in that histogram. Maintain strictly increasing stack heights by popping any bar at least as high as the new one. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For m rows and n columns, the rectangle enumeration takes O(m²n²) time after O(mn) prefix setup, with O(mn) space. The original tries up to m extensions per cell, taking O(m²n) time and O(mn) space. For each histogram, n indexes are each pushed and popped once, so the optimized totals are O(mn) time and O(n) space.

## Explanation of why the algorithm works

Every valid rectangle has a bottom row. On its histogram, the rectangle's columns all have heights at least as high as the rectangle. On a pop, the new bar closes the right side and the remaining stack identifies the nearest strictly lower bar on the left. If an equal-height bar caused the pop, its replacement can still represent the same height with the available left extent. Thus the widest usable span for every relevant height is eventually evaluated.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `["10100","10111","11111","10010"]` | `6` | A rectangle can span several rows and columns |
| `["0"]` | `0` | No occupied cells |
| `["1"]` | `1` | One occupied cell |
| `["111","111"]` | `6` | Increasing heights across rows |
| `["11011"]` | `2` | A zero separates runs |
| `["1","1","0","1"]` | `2` | A zero resets column height |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). The harness also checks every binary grid up to 3 rows and 4 columns against an independent search that inspects every cell of every rectangle.

## Common beginner mistakes

- Using numeric `1` instead of character `'1'` compares against the wrong value.
- Failing to reset a column to zero permits rectangles through a zero cell.
- Using `right-left` instead of subtracting one includes a blocking column.
- Omitting the final flush misses rectangles open at the right edge.

## Interview follow-up questions

- **Return coordinates?** Record stack boundaries and derive the top from the bottom row and popped height.
- **Why is a histogram scan linear despite the nested loop?** Every pushed bar can be popped only once.

## Related practice problems

- [Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) (Hard) is the per-row subproblem.
- [Maximal Square](https://leetcode.com/problems/maximal-square/) (Medium) restricts the shape to equal sides.

## Quick revision notes

- Convert each row into column heights.
- Use an increasing stack to resolve spans; reset at zeros.
