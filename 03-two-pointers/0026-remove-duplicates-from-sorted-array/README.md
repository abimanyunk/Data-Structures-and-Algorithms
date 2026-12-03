# 26. Remove Duplicates from Sorted Array — Easy

[LeetCode problem](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) · Two pointers

## Beginner-friendly problem explanation

Given a sorted array, keep one copy of each value. Put those values at the front of the same array in sorted order and return how many you kept. Java arrays have fixed length, so the judge checks only the first `k` slots, where `k` is the returned count. An underscore below denotes a slot that the judge ignores.

```text
input groups:  [0  0] [1  1  1] [2]
keep:            0      1         2
result:        [ 0, 1, 2 | _, _, _ ]
                          ^
                          k = 3
```

The input is nonempty and its values range from −100 through 100. Because it is sorted, copies of the same value always form one group.

## Prerequisite concepts

- A prefix is a stretch starting at index 0. A prefix of length 3 occupies indexes 0, 1, and 2.
- The read index points to a value to inspect. The write index points to the next output slot. The write index is also the number of kept values.
- `||` is short-circuiting. If `write == 0` is true, Java skips reading `nums[write - 1]`, which would be invalid.

## Progressive hints

1. Circle each run of equal values in `[1,1,2,2,4]`. How many copies from each run should survive?
2. Can you collect those survivors in a separate buffer and copy them back?
3. If the number of survivors never exceeds the number of visited values, can the original array hold the output while you scan it?
4. Where can you look to tell whether this value has already been kept?

## Brute-force implementation with detailed comments

The [buffered baseline](brute-force/Solution.java) scans left to right and adds a value when it differs from the last buffered one. It then copies the buffer's used prefix back into `nums`. This separates reading and writing for a first implementation, at the cost of an extra array. The optimized version meets the in-place goal with constant working storage.

## Step-by-step dry run

For `[0,0,1,1,1,2]`, start with an empty kept prefix and `write = 0`.

| Read | Value | Decision | Kept prefix | Next write |
|---:|---:|---|---|---:|
| 0 | 0 | Keep first value | `[0]` | 1 |
| 1 | 0 | Skip duplicate | `[0]` | 1 |
| 2 | 1 | Write 1 into index 1 | `[0,1]` | 2 |
| 3 | 1 | Skip duplicate | `[0,1]` | 2 |
| 4 | 1 | Skip duplicate | `[0,1]` | 2 |
| 5 | 2 | Write 2 into index 2 | `[0,1,2]` | 3 |

The last write was to index 2, so the length to return is 3.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–2 | Define the class and method that modifies the input and returns the kept count. |
| 3–4 | Start a count at zero and create 201 counters for the inclusive range −100 through 100. |
| 5–7 | Visit every input value. Add 100 to turn it into a valid array index and increment that slot. |
| 8–9 | Sweep the counter array from smallest represented value to largest. A nonzero counter means the value occurred. |
| 10 | Subtract the offset to recover the original value. Write to `nums[j]` and advance `j`. |
| 11–13 | Count one unique value and close the presence check and sweep. |
| 14–16 | Return the number written and close the method and class. |

## Optimized implementation

The [in-place Java version](optimized/Solution.java) uses the output prefix as its memory. Compare each current value with the last kept element. Only write when the value is new. Compared with the original, this works for any range of sorted Java integers and uses no separate counter array.

## Time and space complexity derivation

Let `n` be the input length and `R` the size of the value range. The original visits `n` inputs and `R` counters, costing `O(n + R)` time and `O(R)` auxiliary space. Since this problem fixes `R = 201`, those simplify to `O(n)` time and `O(1)` space relative to `n).

The buffer approach scans `n` items and copies at most `n` back, giving `O(n)` time and `O(n)` extra space. The optimized version scans once, stores only indexes and the current value, and takes `O(n)` time and `O(1)` extra space without relying on the value range.

## Explanation of why the algorithm works

At the start of each scan step, the written prefix contains one copy of each distinct value already seen, in order. The next value is at least as large as the last kept value. If it equals the last one, it is a duplicate. Otherwise it has never appeared and can be appended. The write position is at most the current read position, so a write cannot overwrite unread input. At the end, the prefix contains exactly the requested distinct values.

## Edge cases and test cases

| Input | Expected prefix | Returned k |
|---|---|---:|
| `[5]` | `[5]` | 1 |
| `[0,0,0,0]` | `[0]` | 1 |
| `[-2,-1,0,1,2]` | `[-2,-1,0,1,2]` | 5 |
| `[-100,-100,-1,0,100,100]` | `[-100,-1,0,100]` | 4 |

The [fixtures](tests/cases.json) and [Java harness](tests/Test.java) check the returned count and the prefix in order. Generated tests cover every sorted array of lengths 1–6 over −2 through 2.

## Common beginner mistakes

- Returning the last written index instead of the number of kept elements.
- Returning a new array without updating the supplied one.
- Comparing to one previous value in an unsorted input. Equal values may be separated there.
- Trying to erase unused slots even though only the kept prefix is checked.

## Interview follow-up questions

- **What if each value may appear twice?** Once two values have been written, compare the current value with the element two positions behind the write index.
- **What if the array is unsorted but original order matters?** Track previously seen values in a set, or accept repeated scans to avoid extra storage.
- **Why not use the original counter strategy for any integer?** The needed range can be far larger than the number of input elements.

## Related practice problems

- [Remove Element](https://leetcode.com/problems/remove-element/) (Easy) keeps a prefix using a different condition.
- [Remove Duplicates from Sorted Array II](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/) (Medium) allows two copies of each value.

## Quick revision notes

- Sorted input keeps duplicates adjacent.
- Read every value. Advance write only when accepting a distinct value.
- Return the prefix length. Ignore the suffix.
