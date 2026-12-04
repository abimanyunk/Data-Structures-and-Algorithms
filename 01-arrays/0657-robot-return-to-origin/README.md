# 657. Robot Return to Origin — Easy

[LeetCode problem](https://leetcode.com/problems/robot-return-to-origin/)

## Beginner-friendly problem explanation

A robot starts at `(0,0)` and walks one unit for each letter: L, R, U, or D. Return true if it ends exactly where it started. It may take any path along the way. Only the final position matters.

```text
          (0,1)
           ^  |
         U |  | D
           |  v
          (0,0)    UD ends at the origin
```

## Prerequisite concepts

- The x coordinate tracks horizontal travel and y tracks vertical travel.
- Right and left affect x in opposite directions. Up and down do the same for y.
- The origin is reached only when both signed totals are zero.

## Progressive hints

1. Which two moves cancel horizontally?
2. Which two cancel vertically?
3. Can you track just the current position instead of storing the path?

## Brute-force implementation with detailed comments

Count each of the four directions with a separate pass, then compare left with right and up with down. The logic is simple but reads the input several times. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `RRDDLU`, the successive positions are `(1,0)`, `(2,0)`, `(2,−1)`, `(2,−2)`, `(1,−2)`, and `(1,−1)`. Return false.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–3 | Declare the method and start both coordinates at zero. |
| 4–8 | Read each character and update the matching coordinate in the correct direction. |
| 9–12 | Return whether both coordinates are zero. |

## Optimized implementation

Use one pass and two integer offsets. A switch states directly which move changes each coordinate. Reading characters by index avoids the temporary char-array copy made by the original. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The four-count baseline reads 4n characters and therefore takes O(n) time with O(1) storage. The optimized version reads n characters, also O(n), and uses O(1) auxiliary space. The original's explicit character array uses O(n) temporary storage.

## Explanation of why the algorithm works

After each processed move, x equals right steps minus left steps and y equals up steps minus down steps. The update preserves both equations. The final position is the origin exactly when both differences are zero.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"UD"` | `true` | Vertical cancellation |
| `"LL"` | `false` | Two steps left |
| `"RRDDLU"` | `false` | Neither coordinate returns to zero |
| `"LRUD"` | `true` | Both axes cancel |
| `"UUUDDDLR"` | `true` | Unequal move ordering does not affect the endpoint |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Adding x and y together can hide an offset like `(1,−1)`.
- Treating a return halfway through the walk as the final result is incorrect.
- Checking only even length is insufficient.

## Interview follow-up questions

- **Track whether the robot ever revisits the origin?** Check both coordinates after every step, excluding the initial point if needed.
- **Block movement with obstacles?** Simulate the actual successful moves; simple direction counts may no longer determine the endpoint.

## Related practice problems

- [Robot Bounded In Circle](https://leetcode.com/problems/robot-bounded-in-circle/) (Medium) adds a facing direction and repeating commands.
- [Destination City](https://leetcode.com/problems/destination-city/) (Easy) also focuses on a final position, but with named locations.

## Quick revision notes

- Track horizontal and vertical offsets separately.
- Return true only if both offsets end at zero.
