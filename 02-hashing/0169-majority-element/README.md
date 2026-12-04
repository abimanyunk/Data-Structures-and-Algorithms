# 169. Majority Element — Easy

[LeetCode problem](https://leetcode.com/problems/majority-element/)

## Beginner-friendly problem explanation

Find the number present in more than half of the array's slots. For five slots it must occupy at least three. The problem guarantees such a value exists. Being the most frequent is not enough by itself; a majority must exceed half.

```text
values:     2  2  1  1  1  2  2
cross out unlike pairs until one kind remains
examples:  (2,1) (2,1) (1,2) -> 2
```

## Prerequisite concepts

- Frequency means the number of times a value appears.
- A hash map can store `value → count`.
- Canceling two different items removes at most one majority item and at least one non-majority item.

## Progressive hints

1. Can you count each value by scanning the array again?
2. Could a map avoid repeated scans?
3. If two different values cancel each other, can the strict majority ever be entirely canceled?

## Brute-force implementation with detailed comments

Pick each value as a candidate, scan the input to count all its occurrences, and return if the count exceeds half. This uses no map but repeats work when the majority appears late. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[2,2,1,1,1,2,2]`, the candidate starts at 2 and its score goes 1, 2, 1, 0. The next 1 becomes candidate with score 1, then a 2 cancels it. The final 2 starts a new score of 1 and is returned.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Create the frequency map, maximum count, and current answer. |
| 5–11 | For each number, increment its recorded count, or insert a count of one. |
| 12–16 | When this count is larger than the maximum seen, update `max` and `val`. |
| 17–20 | Print the map for debugging and return the value with the largest count. |

## Optimized implementation

Boyer–Moore voting keeps a candidate and a count of unmatched votes. Start a new candidate when the count is zero, increase it for matches, and decrease it for mismatches. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The baseline can count O(n) items for each of O(n) candidates, for O(n²) time and O(1) space. The original uses expected O(n) map work and O(d) space for d distinct values. Voting scans once with two variables, O(n) time and O(1) space.

## Explanation of why the algorithm works

The score represents uncanceled copies of the current candidate. A mismatch cancels one unmatched item with a different new one. Removing pairs of different values preserves a strict majority in what remains. After the scan, uncanceled copies must therefore belong to the guaranteed majority.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[3,2,3]` | `3` | Simple majority |
| `[2,2,1,1,1,2,2]` | `2` | The vote can fall to zero before the winner returns |
| `[-9]` | `-9` | A negative singleton |
| `[0,0,1,0,2]` | `0` | Zero can be the candidate |
| `[1,2,3,3,3]` | `3` | The majority need not start early |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Testing `>= n/2` accepts values that occur only half the time.
- Treating the vote score as a frequency gives incorrect counts.
- Returning a candidate without a second count is valid only with the existence guarantee.

## Interview follow-up questions

- **What if a majority might not exist?** Verify the final candidate in another scan.
- **Find values appearing more than n/3 times?** Keep up to two candidates and verify their counts.

## Related practice problems

- [Majority Element II](https://leetcode.com/problems/majority-element-ii/) (Medium) generalizes voting.
- [Single Number](https://leetcode.com/problems/single-number/) (Easy) uses a different cancellation rule on a different promise.

## Quick revision notes

- Cancel pairs of different values.
- A strict majority survives cancellation.
