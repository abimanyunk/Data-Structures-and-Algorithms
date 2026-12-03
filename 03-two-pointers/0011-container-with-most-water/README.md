# 11. Container With Most Water — Medium

[LeetCode problem](https://leetcode.com/problems/container-with-most-water/) · Two pointers

## Beginner-friendly problem explanation

Think of the array as a row of vertical boards, one unit apart. Pick two boards as walls. Water can fill the gap only as high as the shorter wall, so multiply the gap by the shorter height. Return the largest such amount, which is a number. The boards between your chosen walls do not change this calculation.

```text
heights:      2       3       1       4
index:        0       1       2       3
              |~~~~~~~~~~~~~~~~~~~~~~|  surface at height 2
              |                      |
              +----------------------+  width = 3

Walls 0 and 3 hold 3 × 2 = 6 units.
```

There are at least two walls and as many as 100,000. A wider pair can win even if one of its walls is short.

## Prerequisite concepts

- An array's first index is 0. The distance from index 1 to index 3 is `3 - 1 = 2`.
- `Math.min(a, b)` gives the smaller of two heights. `Math.max(best, candidate)` keeps the best result seen.
- A pointer here is an integer index. Moving the left pointer inward adds 1. Moving the right pointer inward subtracts 1.

## Progressive hints

1. With exactly two walls, which board limits the water level?
2. Can you compute an amount for every pair of positions?
3. The two end boards give the greatest possible width. What happens to width when either end moves inward?
4. Suppose the left wall is shorter. Can pairing it with any closer right wall improve the result?

## Brute-force implementation with detailed comments

The [Java implementation](brute-force/Solution.java) fixes a left wall, checks every wall to its right, and records the best amount. Starting the second loop at `left + 1` skips the same board and counts each pair only once. Try it first so you can see exactly which pairs the faster method can discard.

## Step-by-step dry run

Use `[2,3,1,4]`. The baseline's six pair amounts are 2, 2, 6, 1, 6, and 1, when sorted by left index and then right index.

| Two-pointer step | Left, right | Width | Shorter wall | Candidate | Best | Move |
|---|---|---:|---:|---:|---:|---|
| 1 | 0, 3 | 3 | 2 | 6 | 6 | Move left to 1 |
| 2 | 1, 3 | 2 | 3 | 6 | 6 | Move left to 2 |
| 3 | 2, 3 | 1 | 1 | 1 | 6 | Move left to 3 |

The pointers now coincide, so there is no pair left. Return 6.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–2 | Declare the judge's class and the method that takes the height array. |
| 3 | Put `start` and `end` at the ends. Despite its name, `area` stores the width, and `max` stores the best area. |
| 5–6 | Continue until the pointers cross. When they meet, the width is zero. |
| 7–11 | If the left wall is shorter, multiply that height by the current width, keep the larger result, and move the left end inward. Subtract one from the width to match. |
| 13–17 | Otherwise the right wall is shorter or tied. Use its height, update the best, then move the right end inward and reduce the width. |
| 18–19 | End the branch and loop body. |
| 20–22 | Return the best amount and close the method and class. |

## Optimized implementation

The [two-pointer implementation](optimized/Solution.java) uses the original algorithm with two simpler details. It computes the width from the indexes each time, so the distance cannot fall out of sync, and stops before checking the same wall twice. When heights tie, moving either pointer is safe.

## Time and space complexity derivation

For `n` walls, the baseline checks `n-1` partners for the first wall, `n-2` for the next, and so on. That adds up to `n(n-1)/2`, giving `O(n²)` time. The two-pointer versions close the gap by one per step, so they take `O(n)` time. Each version stores only a fixed number of integers and uses `O(1)` auxiliary space.

## Explanation of why the algorithm works

Suppose the left wall is no taller than the right. We have already measured the widest remaining container that uses the left wall. Any nearer right wall has a smaller width and can hold water no higher than this same left wall. None of those pairs can improve the best result, so dropping the left wall is safe. The same argument applies in reverse when the right wall is shorter. Every discarded pair is covered by a candidate already measured, so the best measured amount is the global maximum.

## Edge cases and test cases

| Heights | Expected | What it checks |
|---|---:|---|
| `[1,1]` | 1 | Only one pair |
| `[0,0,0]` | 0 | Walls cannot hold water |
| `[5,5,5,5]` | 15 | Ties and widest pair |
| `[1,2,4,3]` | 4 | The outermost pair is not best |
| `[1,8,6,2,5,4,8,3,7]` | 49 | A winning pair away from the first position |

The [fixtures](tests/cases.json) and [Java runner](tests/Test.java) also cover every array of lengths 2–6 with heights from 0 through 3.

## Common beginner mistakes

- Multiplying by the taller wall counts water that would spill.
- Using `right - left + 1` counts board positions instead of measuring the gap.
- Moving the taller wall can miss a better container that still uses it.
- Sorting the array changes the distances between the original boards.

## Interview follow-up questions

- **Can either pointer move on a tie?** Yes. Keeping either side and reducing the width cannot improve that side's best known result.
- **What if you must return the pair?** Save the two indexes each time `best` improves and define a rule for ties.
- **How would you support uneven spacing?** Use the difference between sorted wall coordinates. Moving inward still shrinks the width.

## Related practice problems

- [Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) (Medium) also uses an argument that safely discards one endpoint.
- [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) (Hard) computes water above positions across the entire array, which is a different quantity.

## Quick revision notes

- Area is `(right - left) * min(height[left], height[right])`.
- Evaluate the pair before moving a pointer. Move the shorter wall.
- Brute force tests every pair. Two pointers test a linear number of pairs.
