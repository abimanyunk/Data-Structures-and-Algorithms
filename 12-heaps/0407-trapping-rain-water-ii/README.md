# 407. Trapping Rain Water II — Hard

[LeetCode problem](https://leetcode.com/problems/trapping-rain-water-ii/)

## Beginner-friendly problem explanation

Each grid entry is the height of a tower. Water can spill outward from any border and can flow between neighboring cells that share an edge. Return the total depth of water that stays above all cells after it settles. A low outlet can drain a basin even if most of its walls are tall.

```text
3 3 3       3 0 3
3 1 3       3 1 3
3 3 3       3 3 3
center holds   center drains north;
2 units        height-0 boundary is open
```

## Prerequisite concepts

- At a fixed water level, cells lower than the level connect wherever they share an edge.
- A priority queue returns the currently lowest escape boundary first.
- A frontier stores cells that have been discovered but whose neighbors still need checking.

## Progressive hints

1. Can a border cell ever trap water above itself?
2. At a fixed height, which low cells can leak to the outside?
3. How can the lowest open boundary tell you the next cell's water depth?
4. When a low neighbor fills, which height should represent it in later steps?

## Brute-force implementation with detailed comments

The reference checks one integer water level at a time. Flood every low cell reachable from a low border cell. Every low cell the flood cannot reach contributes one trapped unit at that level. This is straightforward but repeats reachability work across levels. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For the 3×3 bowl with walls of height 3 and center of height 1, the heap starts with height-3 border cells. Once a border cell reaches the center, it adds `3−1=2` and enqueues the center at effective height 3. The center is marked immediately, so no other wall adds it again.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–9 | Import the heap and allocate the visited matrix. Heap entries store effective height, row, and column. |
| 11–25 | Seed both columns and both rows. Corner cells can be inserted twice, but they are already marked. |
| 27–34 | Initialize total and directions. Pop the current lowest effective boundary. |
| 35–39 | Find each unvisited four-way neighbor inside the grid. |
| 40–44 | Add any trapped depth, enqueue the higher of the boundary or neighbor height, and mark it visited. |
| 45–49 | Continue until the frontier is empty, then return the total. |

## Optimized implementation

Start with each border cell exactly once and expand inward with a min-heap. If a popped boundary of level h reaches a lower neighbor, fill that neighbor to h. If the neighbor is higher, it becomes its own higher boundary. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

Let V be the number of cells and H the largest height. The level-based reference can scan V cells for each of H levels, taking O(HV) time and O(V) space. In the heap methods, each cell enters and leaves the heap once, apart from the original's duplicated boundary entries. This takes O(V log V) time and O(V) space.

## Explanation of why the algorithm works

To reach the outside, water above a cell must cross some path to the border. The minimum over such paths of the highest tower on the path is the cell's spill level. The heap expands in nondecreasing order of known spill levels. When a neighbor is first reached, its best possible level is at least the popped level and at least its own height. The current path achieves that maximum, so filling to this level is both possible and exact.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[[1,4,3,1,3,2],[3,2,1,3,2,4],[2,3,3,2,3,1]]` | `4` | Several pockets drain at different heights |
| `[[3,3,3],[3,1,3],[3,3,3]]` | `2` | A single enclosed cell |
| `[[3,0,3],[3,1,3],[3,3,3]]` | `0` | A low border opens a drain |
| `[[5,5,5],[5,5,5]]` | `0` | Two rows leave no interior |
| `[[4,4,4,4],[4,1,1,4],[4,2,3,4],[4,4,4,4]]` | `9` | Several interior depths |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). The harness also checks every 3×3 grid with heights from 0 through 2 against the single-center formula.

## Common beginner mistakes

- Looking only at one row or column can miss a turning escape path.
- Adding the neighbor's ground height to the heap after filling it forgets its effective water level.
- Marking too late can count the same cell more than once.

## Interview follow-up questions

- **Can diagonal leakage be allowed?** Use eight neighbors in both the level flood and the heap.
- **How would you return a water-depth map?** Store each newly determined depth at its corresponding cell while also summing them.

## Related practice problems

- [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) (Hard) is the one-dimensional version.
- [Swim in Rising Water](https://leetcode.com/problems/swim-in-rising-water/) (Hard) likewise minimizes the highest point on a path.

## Quick revision notes

- Process the lowest escape frontier first.
- Store effective height and visit each cell once.
