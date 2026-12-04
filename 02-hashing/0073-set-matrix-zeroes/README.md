# 73. Set Matrix Zeroes — Medium

[LeetCode problem](https://leetcode.com/problems/set-matrix-zeroes/)

## Beginner-friendly problem explanation

For every zero in the original matrix, set its entire row and entire column to zero. Update the given matrix. A zero you create during the update does not start a new row or column change.

```text
before         after
1 1 1          1 0 1
1 0 1    ->    0 0 0
1 1 1          1 0 1
```

## Prerequisite concepts

- A row shares the first coordinate; a column shares the second.
- A marker records a decision for later without making the full update yet.
- The top-left cell belongs to both the first row and the first column.

## Progressive hints

1. What goes wrong if each newly written zero triggers more changes?
2. What information could you store during a read-only scan?
3. Can the matrix itself hold the row and column markers?
4. How will you tell whether the first row and first column originally needed clearing?

## Brute-force implementation with detailed comments

Make a snapshot of the input. For each zero in that snapshot, clear its corresponding row and column in the real matrix. This keeps the decision data unchanged but may clear the same cells many times. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

In the illustrated matrix, neither first border needs clearing from an original zero. The center zero writes markers at `(1,0)` and `(0,1)`. Use those to clear interior cells in row 1 or column 1. The marked border cells are already zero and the other border cells stay as they were.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Define the method and allocate marker arrays sized by rows and columns. |
| 5–15 | Scan every cell. For a zero, mark its row and column with 1. |
| 16–25 | Scan again and write zero wherever either marker is set. |
| 26–27 | Finish the method and class. The caller uses the changed matrix. |

## Optimized implementation

Record two flags for the first row and column. Then use `matrix[row][0]` and `matrix[0][col]` as markers for interior zeros. Update the interior before applying the two border flags. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For m rows and n columns, the snapshot baseline costs O(mn + z(m+n)) time for z starting zeros and O(mn) storage. The original uses two full scans, O(mn) time and O(m+n) marker storage. The border-marker method takes O(mn) time and O(1) auxiliary space.

## Explanation of why the algorithm works

After marking, the border slot for each interior row or column is zero exactly when that row or column contains an original zero, including one on the border. Updating only the interior preserves those markers. The separately saved flags handle the two borders without confusing their shared corner.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[[1,1,1],[1,0,1],[1,1,1]]` | `[[1,0,1],[0,0,0],[1,0,1]]` | Interior zero |
| `[[0,1,2,0],[3,4,5,2],[1,3,1,5]]` | `[[0,0,0,0],[0,4,5,0],[0,3,1,0]]` | First-row markers and a non-square input |
| `[[1],[0],[3]]` | `[[0],[0],[0]]` | Single column |
| `[[1,0,3]]` | `[[0,0,0]]` | Single row |
| `[[1,2],[3,4]]` | `[[1,2],[3,4]]` | No original zeros |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Writing interior zeros during the marker scan can create cascades.
- Clearing the first row too early loses the column markers.
- Using only the top-left cell cannot represent two independent flags.

## Interview follow-up questions

- **Can an input integer be used as a sentinel?** The full integer range can be present, so a chosen number might already be valid.
- **How could you keep the input unchanged?** Read it while building a separate output matrix using row and column flags.

## Related practice problems

- [Game of Life](https://leetcode.com/problems/game-of-life/) (Medium) also separates observation from update.
- [Rotate Image](https://leetcode.com/problems/rotate-image/) (Medium) practices in-place matrix updates.

## Quick revision notes

- Decide from original zeros only.
- Mark on borders, clear the interior, then clear borders if needed.
