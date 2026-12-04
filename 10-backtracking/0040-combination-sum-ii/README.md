# 40. Combination Sum II — Medium

[LeetCode problem](https://leetcode.com/problems/combination-sum-ii/) · Sorting · Backtracking

## Beginner-friendly problem explanation

Think of each array entry as a physical card. Find all ways to pick cards whose numbers add up to the target. You can pick each card at most once. Two cards can show the same number, so `[1,1,3]` is allowed if you have two separate 1 cards. Report each group of values once, even if different cards produce that group.

```text
cards:      [1a] [1b] [2] [3]     target = 3
choice A:    ^         ^          [1,2] using 1a
choice B:         ^    ^          [1,2] using 1b (same answer)
choice C:                  ^      [3] is another answer
```

All candidates and the target are positive. The input can have up to 100 candidates, and the target is at most 30. Choosing a card always decreases the amount still needed.

## Prerequisite concepts

- A subset uses some of the input positions. A combination here is identified by its values, so choosing two different copies of 1 can produce the same reported group.
- Recursion lets a method try a smaller version of its own task. Here the smaller task uses the positions after the most recent choice.
- Backtracking means make a choice, explore, then undo it to try a different choice. The current choices are stored in a list called the path.
- Sorting groups equal values and makes it safe to stop considering choices larger than the remaining target.

## Progressive hints

1. For each card, what two actions could you try?
2. How can you store combinations so that reordered copies compare equally?
3. When you select a card at index `i`, where should the next search start?
4. If two equal cards are both options for the next slot, can the second open a new value combination?
5. Is choosing another equal card later in an already-started combination still valid?

## Brute-force implementation with detailed comments

The [include-or-skip baseline](brute-force/Solution.java) sorts a copy, then tries taking or skipping each position. It stops a path when the remaining sum turns negative or reaches zero. Because this visits duplicate value choices, it saves snapshots of successful paths in a set. The sorted paths are already in a consistent order for comparison.

## Step-by-step dry run

Sort `[2,5,2,1,2]` to get `[1,2,2,2,5]`. Start at index 0 needing 5.

| Current path | Still need | What happens |
|---|---:|---|
| `[]` | 5 | Choose 1 at index 0 |
| `[1]` | 4 | Choose 2 at index 1 |
| `[1,2]` | 2 | Choose another 2 at index 2. This is a new recursion depth. |
| `[1,2,2]` | 0 | Save a copy, then undo the last choice |
| `[1,2]` | 2 | Skip the identical choice at index 3 at this depth. Stop at 5, which is too large. |
| `[1]` | 4 | After undoing index 1, skip the other 2s at this depth. Stop at 5. |
| `[]` | 5 | Try a first 2. That branch cannot reach 5 using the remaining values. |
| `[]` | 5 | Skip extra first-2 choices. Choose 5 and save `[5]`. |

Return `[[1,2,2],[5]]` in any order.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json). The runner supplies the [judge-style imports](tests/java-imports.txt) only in a temporary compilation copy.

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–3 | Declare the class, accept candidates and target, and create the list of answers. |
| 4 | Sort the supplied array in place. |
| 5–7 | Start the helper at index zero with an empty path, then return the collected answers. |
| 8 | Accept the start index, candidates, amount still needed, saved results, and current path `ds`. |
| 9–12 | If the remaining target is zero, copy the path into the answers and stop this branch. The copy keeps later edits to `ds` from changing the saved answer. |
| 14 | Try every index that is still available as the next choice. |
| 15 | Skip an equal value after the first occurrence at this depth. Notice the check is against `ind`, the start of this call. |
| 16 | Stop when a value exceeds the remaining target. Every later value is at least as large. |
| 18–19 | Choose the value, move the next search past its index, and decrease the amount needed. |
| 20–23 | Remove the choice before trying the next index, then close the loop and class. |

## Optimized implementation

The [duplicate-aware Java search](optimized/Solution.java) uses the same pruning logic as the original, on a copy of the input. It only searches each choice of next value once per recursion depth. It stops scanning when the candidate is too large and creates a copy of the path only for a match. This avoids generating equal answers and then deduplicating them in a set.

## Time and space complexity derivation

With `n` candidates, the baseline has up to two branches per position, for at most `O(2^n)` search nodes. Copying or hashing one matching path can cost up to `O(n)`, so a loose worst-case time bound is `O(n · 2^n)` after sorting. The duplicate-aware method also has an exponential worst-case upper bound, with the same loose `O(n · 2^n)` time bound including output. Sorting, duplicate skipping, and the positive-target cutoff can greatly reduce the search on actual inputs.

The baseline's recursion can descend through all `n` positions, even on skip branches. Its stack, path, and sorted copy need `O(n)) space, plus the set of matched combinations and their snapshots. The optimized version uses `O(n)) auxiliary space for its sorted copy, stack, and path, beyond saved results. Its path depth is also bounded by the target because every selected value is at least 1.

## Explanation of why the algorithm works

Every recursive choice advances the starting index, so no position is reused. If a candidate exceeds the remaining amount, adding that candidate or any larger one overshoots. Because the values are positive, further choices cannot fix the overshoot.

At a given depth, choosing the first eligible copy of a value leaves access to all positions after the later copies. Any value combination possible using a later copy can therefore also be built using the first copy. Skipping a later copy at that same depth loses no answer. A deeper call starts at a new index, so it can still choose a second equal card when the combination needs it. Only paths that exactly use up the target are recorded.

## Edge cases and test cases

| Candidates | Target | Expected | Why |
|---|---:|---|---|
| `[1,1,1,1]` | 2 | `[[1,1]]` | Many index paths, one value answer |
| `[3]` | 3 | `[[3]]` | One exact match |
| `[2]` | 4 | `[]` | Cannot reuse that 2 |
| `[4,6]` | 3 | `[]` | Every candidate overshoots |
| `[10,1,2,7,6,1,5]` | 8 | `[[1,1,6],[1,2,5],[1,7],[2,6]]` | Several answers with different lengths |

The [fixtures](tests/cases.json) and [runner](tests/Test.java) check ordering-independent answers and reject duplicate output groups. The runner compares 1,000 seeded cases with direct subset enumeration.

## Common beginner mistakes

- Recursing from `i` instead of `i + 1` permits reuse of the same position.
- Skipping equal numbers at every depth loses valid groups such as `[1,1]`.
- Saving the mutable path directly lets later calls change answers already collected.
- Forgetting to undo a choice causes unrelated branches to share leftover values.

## Interview follow-up questions

- **What if each number can be reused?** Keep the chosen index available in the next call and define how duplicates are removed.
- **Why does the overshoot rule need positivity?** A negative value could reduce a sum that already exceeds the target. This search's stopping rules rely on positive values.
- **How could you count answers instead of returning them?** Group equal candidates by value and count ways over value groups and remaining sums, considering how many copies of each value can be used.

## Related practice problems

- [Combination Sum](https://leetcode.com/problems/combination-sum/) (Medium) permits reuse of a candidate.
- [Subsets II](https://leetcode.com/problems/subsets-ii/) (Medium) removes duplicate groups without a sum target.
- [Combination Sum III](https://leetcode.com/problems/combination-sum-iii/) (Medium) adds a fixed number of choices.

## Quick revision notes

- Sort, choose a card, recur from the next index, then undo the choice.
- Skip equal siblings at one depth. Equal values at different depths can be valid.
- Stop when the next candidate is too large. Copy the path when the remainder is zero.
