# 80. Remove Duplicates from Sorted Array II — Medium

[LeetCode problem](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/)

## Beginner-friendly problem explanation

Keep up to two copies of each value in the sorted input. Put the retained values at the front of the same array, preserving order, and return the retained count. The judge ignores the rest of the array.

```text
input:        [1 1 1] [2 2] [3]
keep:          ^ ^     ^ ^   ^
valid prefix: [1,1,2,2,3 | _]   return 5
```

## Prerequisite concepts

- Sorted equal values are adjacent.
- The kept prefix ends just before the write index.
- If the current value equals the entry two places before the write index, two copies are already in the prefix.

## Progressive hints

1. How many items should survive a run of length one? Length four?
2. How do you recognize the third copy by looking in the output?
3. Can you always write at or behind your current reading position?

## Brute-force implementation with detailed comments

Copy the input and count consecutive equal values during a scan of that copy. Write only the first two in each run into the original. This is a reference that uses an extra array; the final solution reads and writes in one array. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[1,1,1,2,2,3]`, write the first two 1s. When the third 1 arrives, the value two slots behind the write index is 1, so skip it. The next two candidates are 2 and both fit. The last 3 also fits. Return 5.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Start with the first item kept, and set `count` to an out-of-range sentinel. Despite its name it records the value whose second copy was accepted. |
| 5–10 | An equal neighbor is another copy. Keep it only if this value has not already been recorded as having two copies. |
| 11–15 | A value different from its predecessor starts a new run and is always kept. |
| 16–18 | Return the count written in the prefix. |

## Optimized implementation

Scan the input once. Keep a value when fewer than two items have been written or it differs from the kept value two positions back. This needs no sentinel or current-run field. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The baseline copies and scans n values, taking O(n) time and O(n) auxiliary space. The original and optimized implementations each scan n values and use O(1) auxiliary space.

## Explanation of why the algorithm works

In sorted order, if the element two slots behind the write index equals the incoming value, the most recent kept element equals it too. Writing would create a third copy. Otherwise there is room for this value. The write index never overtakes the read index, so the remaining input is intact.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,1,1,2,2,3]` | `[1,1,2,2,3]` | Remove only the third occurrence |
| `[0,0,1,1,1,1,2,3,3]` | `[0,0,1,1,2,3,3]` | Several runs and surplus copies |
| `[7]` | `[7]` | The first value is always kept |
| `[-10000,-10000,-10000]` | `[-10000,-10000]` | Negative duplicates |
| `[1,2,3]` | `[1,2,3]` | No values are lost |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Comparing only with the last kept value implements at most one, not at most two.
- Looking two slots back when `write < 2` indexes before the array.
- Checking the suffix assumes the judge wants it erased.

## Interview follow-up questions

- **At most t copies?** Check the value t slots behind the write position, with a separate rule if t is zero.
- **Unsorted input?** Track counts per value when the original order must remain.

## Related practice problems

- [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) (Easy) keeps one copy.
- [Remove Element](https://leetcode.com/problems/remove-element/) (Easy) compacts a prefix by a different predicate.

## Quick revision notes

- Read all values; write only accepted copies.
- Skip when `write >= 2` and the value equals `nums[write-2]`.
