# 763. Partition Labels — Medium

[LeetCode problem](https://leetcode.com/problems/partition-labels/)

## Beginner-friendly problem explanation

Cut the string into as many contiguous pieces as possible so no letter appears in two different pieces. Return the sizes of the pieces in order. If an a occurs at positions 0 and 2, both must belong to the same piece, including the character in between.

```text
abac -> [aba] | [c]
 a...a must stay together; c can be separate
part sizes = [3,1]
```

## Prerequisite concepts

- A letter's last occurrence is the furthest index you need to include when that letter appears in a piece.
- An interval's endpoint can grow when a new letter inside it extends farther right.
- A greedy cut takes the first safe boundary.

## Progressive hints

1. How would you find the last copy of each letter?
2. If the current piece must already extend to position 4 and you see another letter ending at 8, what changes?
3. Why cut as soon as every seen letter fits?

## Brute-force implementation with detailed comments

Find last occurrences on demand using Java's `lastIndexOf` for every inspected character. Extend the current boundary and cut when it closes. The logic is simple but can rescan the same suffix many times. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `abac`, index 0 contains a, whose final position is 2. Index 1 contains b, which ends at 1 and does not extend the boundary. At index 2 the piece can close with length 3. Then c forms a length-one piece.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–8 | Create a table of last positions and fill it by scanning the string. |
| 10–16 | Track the current start and enlarge its endpoint when a seen letter ends farther right. |
| 17–21 | When the current index reaches the endpoint, record the piece size and start a new piece. |
| 22–25 | Return the list of part sizes. |

## Optimized implementation

Precompute every letter's final position once. Then scan and update the current endpoint with the rightmost final position of any letter seen in this part. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

Repeated `lastIndexOf` calls can take O(n²) time in the baseline. The original and precomputed variant use two O(n) passes and O(σ) lookup storage for alphabet size σ. The sizes themselves occupy the result list.

## Explanation of why the algorithm works

A valid part beginning at start cannot end before the last occurrence of any letter it already contains. The algorithm extends the required end exactly when such a letter requires it. Reaching that end gives the earliest valid cut. Moving a valid later cut back to this point cannot split a letter, and leaves at least as much room for future cuts, so taking every earliest cut maximizes the number of parts.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"ababcbacadefegdehijhklij"` | `[9,7,8]` | Several maximal valid parts |
| `"eccbbbbdec"` | `[10]` | One letter forces expansion across all parts |
| `"abcd"` | `[1,1,1,1]` | Every character can be separate |
| `"aabb"` | `[2,2]` | Repeated letters remain grouped |
| `"abac"` | `[3,1]` | Cut once the last repeated letter has finished |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Cutting immediately after the first letter ends can ignore another letter's later occurrence inside the part.
- Using the first index of a letter gives a boundary that's too early.
- Computing length as `end-start` misses one position.

## Interview follow-up questions

- **Return the pieces themselves?** Save each start/end pair and take the corresponding substring.
- **If uppercase letters are allowed?** Use a larger table or a map keyed by character.

## Related practice problems

- [Merge Intervals](https://leetcode.com/problems/merge-intervals/) (Medium) connects overlapping ranges.
- [Maximum Number of Non-Overlapping Substrings](https://leetcode.com/problems/maximum-number-of-non-overlapping-substrings/) (Hard) seeks more general complete-character intervals.

## Quick revision notes

- Remember the last occurrence of every letter.
- Extend until all included letters finish; cut there.
