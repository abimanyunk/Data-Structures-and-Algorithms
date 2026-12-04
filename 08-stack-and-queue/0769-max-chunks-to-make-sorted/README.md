# 769. Max Chunks To Make Sorted — Medium

[LeetCode problem](https://leetcode.com/problems/max-chunks-to-make-sorted/)

## Beginner-friendly problem explanation

The array is a permutation of `0,1,…,n−1`, so every value occurs exactly once. Split it into as many contiguous chunks as possible such that sorting each chunk and then putting them back together produces the full sorted array.

```text
input:  [1 0] | [2] | [3 4]
sort:   [0 1] | [2] | [3 4]
you can also cut the last chunk into [3] | [4], giving 4 chunks
```

## Prerequisite concepts

- In the fully sorted array, index i must hold value i.
- A prefix of length i+1 can be final only if it contains exactly the values 0 through i.
- With unique nonnegative values, having i+1 distinct values all at most i means every value in that range is present.

## Progressive hints

1. Where can a value 4 be placed in the sorted array?
2. Could you close a prefix ending at index 2 if it already contains a 4?
3. What is enough to check instead of sorting every prefix?

## Brute-force implementation with detailed comments

Starting at the next unassigned part, grow a candidate chunk and track its minimum and maximum. A chunk can close when its distinct values span exactly the target positions for that chunk. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[1,0,2,3,4]`, the running maximum at index 0 is 1, so do not cut. At index 1 it is still 1, so `[1,0]` can sort itself into `[0,1]`. The next three values each equal their indexes, allowing four chunks in total.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Handle an absent or empty input defensively. |
| 6–8 | Initialize the chunk count and maintain the greatest value seen in the prefix. |
| 9–11 | When the prefix maximum equals the current index, count a safe boundary. |
| 13–15 | Return the number of boundaries. |

## Optimized implementation

Scan once, keeping only the overall prefix maximum. Whenever it equals the current index, finish a chunk. The accepted original already uses this efficient boundary test. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The direct expanding-chunk baseline takes O(n) time because it consumes each position only once and accumulates its min and max as it goes. The optimized version removes one running extreme and has the same O(n) time and O(1) space. Explicitly sorting and checking each candidate interval would take more work.

## Explanation of why the algorithm works

At index i, a maximum of i means the i+1 unique input values seen so far fill every value from 0 through i. The previous safe boundary already closed a smaller exact prefix, so the new portion contains exactly the missing values between the two boundaries. Every such boundary can be used simultaneously, and a larger prefix maximum makes a boundary impossible.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[4,3,2,1,0]` | `1` | Reversed arrangement cannot cut early |
| `[1,0,2,3,4]` | `4` | First chunk swaps two; then singletons |
| `[0,1,2]` | `3` | Already sorted |
| `[0]` | `1` | One element |
| `[2,0,1,4,3]` | `2` | Two nontrivial chunks |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Applying the permutation condition to arrays with duplicates can give the wrong result.
- Using the current value instead of the prefix maximum misses earlier misplaced values.
- Treating a safe boundary as optional can undercount the maximum.

## Interview follow-up questions

- **What if arrays can have duplicates?** Use a more general prefix maximum and suffix minimum boundary test.
- **Return the chunks?** Save the boundary index whenever the maximum equals the index.

## Related practice problems

- [Max Chunks To Make Sorted II](https://leetcode.com/problems/max-chunks-to-make-sorted-ii/) (Hard) allows arbitrary values.
- [Partition Labels](https://leetcode.com/problems/partition-labels/) (Medium) greedily cuts at all safe boundaries.

## Quick revision notes

- Safe cut at i iff the prefix maximum is i.
- Unique values 0 through n−1 make the test sufficient.
