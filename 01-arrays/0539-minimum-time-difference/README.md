# 539. Minimum Time Difference — Medium

[LeetCode problem](https://leetcode.com/problems/minimum-time-difference/)

## Beginner-friendly problem explanation

Given times on a repeating 24-hour clock, return the smallest difference in minutes between any two. The clock wraps at midnight. `23:59` and `00:00` are one minute apart even though their minutes-since-midnight numbers differ by 1,439.

```text
23:58 -> 23:59 -> 00:00 -> 00:01
            ^        ^      gap = 1 minute
```

## Prerequisite concepts

- A day has 1,440 minutes.
- Convert `HH:MM` to minutes since midnight using `60×hour + minute`.
- On a circle the distance between two positions is the smaller of the two arcs connecting them.

## Progressive hints

1. How could you calculate both arcs for each pair?
2. If times are in chronological order, can a non-neighbor have the smallest gap?
3. Can the fixed 1,440-minute domain replace sorting?

## Brute-force implementation with detailed comments

Convert each time to minutes, compare every pair, and take the smaller of the direct and midnight-crossing differences. This is easy to verify on short examples. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `23:59,00:03,00:00`, the marked minutes are 1,439, 3, and 0. The sorted gaps are 3 and 1,436. The circular gap is `1440−1439+0=1`, which wins.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–10 | Allocate a minute array. Parse hours and minutes from each string and convert each time. |
| 13–20 | Sort the times and record the smallest difference between consecutive values. |
| 22–28 | Also check the wraparound gap from the last value to the first and return the smaller result. |

## Optimized implementation

Mark a boolean array indexed by minute. A second occurrence at the same minute gives zero immediately. Walk the marked minutes in ascending order, measuring adjacent gaps and then the wraparound gap. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For n times, the baseline compares O(n²) pairs and stores O(n) converted times. The original sorts in O(n log n) time and uses O(n) storage. Using M=1,440 minute slots, the optimized scan takes O(n+M) time and O(M) storage; M is fixed.

## Explanation of why the algorithm works

Any arc from one present point to another consists of one or more gaps between adjacent present points. Its length cannot be smaller than every gap it contains. Therefore the minimum pair distance is one of the adjacent gaps, including the one across midnight. Duplicates make the minimum exactly zero.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `["23:59","00:00"]` | `1` | The shortest gap crosses midnight |
| `["00:00","23:59","00:00"]` | `0` | Repeated timestamps |
| `["12:00","13:45","12:30"]` | `30` | Sorted neighbors |
| `["06:00","18:00"]` | `720` | Half a day in either direction |
| `["01:05","01:07","20:00"]` | `2` | Parsing leading zeroes |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Ignoring the last-to-first gap misses midnight cases.
- Subtracting the HHMM numbers treats hours as if they contain 100 minutes.
- Stopping at a repeated string without verifying its parsed minute can be wrong if the format changes.

## Interview follow-up questions

- **Finer than one minute?** Increase the bucket scale if it is still small, or sort the timestamps.
- **Return the pair?** Track the two endpoint times whenever the best gap changes.

## Related practice problems

- [Minimum Absolute Difference](https://leetcode.com/problems/minimum-absolute-difference/) (Easy) compares sorted neighbors without a wrap.
- [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) (Easy) checks the special case where the distance is zero.

## Quick revision notes

- Convert time to one integer minute index.
- Check adjacent gaps and the midnight wrap.
