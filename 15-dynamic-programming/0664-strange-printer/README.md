# 664. Strange Printer — Hard

[LeetCode problem](https://leetcode.com/problems/strange-printer/)

## Beginner-friendly problem explanation

The printer can print one repeated character over any contiguous stretch per turn. A later turn can overwrite earlier characters. Find the fewest turns needed to make the target exactly. For `aba`, you can print `aaa` and replace only the center with `b`.

```text
blank: _ _ _
turn 1: a a a
turn 2: a b a   target reached
```

## Prerequisite concepts

- A turn can supply several equal positions, even when a later turn must repair something between them.
- An interval is a contiguous span described by its two endpoints.
- An interval DP stores the best answer for progressively larger spans.

## Progressive hints

1. How would you print the first position by itself?
2. If the same letter appears again, could one turn supply both copies?
3. What happens to the work inside and after the stretch when two endpoints share a turn?

## Brute-force implementation with detailed comments

Recursively try printing the first position separately or pairing its turn with each later matching position. Compute both subinterval costs anew. This illustrates the choices but repeats answers for the same intervals. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `aba`, printing `a` separately followed by `ba` costs 3. Pair the first a with the last a instead. The middle `b` costs one turn, and the shared a costs one, totaling 2.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–8 | Prepare a character array and a table initialized to −1 for unanswered ranges. |
| 9–14 | Return zero for an empty range and reuse a previously recorded answer. |
| 16–18 | Try one separate turn for the first letter, plus the optimal rest. |
| 19–27 | For each matching position k, reuse an a turn from the left interval and solve the suffix after k separately. |
| 28–30 | Cache and return the smallest cost found. |

## Optimized implementation

Compress neighboring duplicates, then fill the intervals from short to long. Start a range by printing its first letter separately. For each later matching letter, merge the first letter into that position's printing turn and add the cost of the middle. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

With n input characters, the uncached split recursion has exponential time, bounded by O(3^n), and O(n) stack depth. The original stores O(n²) intervals and scans up to n match positions per interval, taking O(n³) time and O(n²) space. After compressing to m runs, the bottom-up version takes O(n+m³) time, with O(m) characters in the compression buffer and O(m²) total auxiliary space.

## Explanation of why the algorithm works

Adjacent equal positions can act as one: any plan on the original can omit one of a pair, and any plan on the compressed text can expand each turn over duplicated positions. On a remaining interval, consider the turn that leaves the leftmost position correct. It either supplies just that endpoint's final letter, or also supplies a later final matching position k. In the second case the endpoint can share the turn that prints k, while the middle can be printed afterward inside its own bounds. Taking the minimum over these splits accounts for both choices.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"aaabbb"` | `2` | One turn per distinct run |
| `"aba"` | `2` | Print through the middle, then overwrite it |
| `"abcba"` | `3` | Nested reuse |
| `"ababa"` | `3` | Separate same-letter regions can share a turn |
| `"z"` | `1` | Single character |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). The harness simulates every possible single print turn with breadth-first search and checks all 126 a/b targets of lengths one through six.

## Common beginner mistakes

- Treating each run independently misses opportunities to overwrite, such as `aba`.
- Adding one for a shared turn counts it twice.
- Filling large intervals before small ones reads unavailable costs.

## Interview follow-up questions

- **Return the sequence of turns?** Save which split achieves each best value, then reconstruct where the shared turn extends.
- **Why can equal adjacent letters be compressed?** Their copies can be painted together whenever a turn covers their single representative.

## Related practice problems

- [Remove Boxes](https://leetcode.com/problems/remove-boxes/) (Hard) also benefits from grouping equal symbols across intervals.
- [Burst Balloons](https://leetcode.com/problems/burst-balloons/) (Hard) solves shorter intervals before combining them.

## Quick revision notes

- Try a separate first letter or reuse a matching letter's turn.
- Cache or tabulate every interval.
