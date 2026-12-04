# 350. Intersection of Two Arrays II — Easy

[LeetCode problem](https://leetcode.com/problems/intersection-of-two-arrays-ii/)

## Beginner-friendly problem explanation

Return the values shared by two arrays. If a number appears three times in one array and once in the other, report it once. The order of the returned values does not matter.

```text
first:  [1, 2, 2, 2, 4]
second: [2, 2, 5]
shared:     2  2         min(3,2) copies
```

## Prerequisite concepts

- Each input slot can be paired at most once.
- A frequency map keeps a count for each value.
- A sorted two-pointer scan can discard the smaller current value when the values differ.

## Progressive hints

1. What could you mark after pairing one slot from the second input?
2. Could a map store the number of slots left for each value?
3. How would sorting both arrays let two pointers find the same pairs?

## Brute-force implementation with detailed comments

For each first-array value, scan the second array for an equal unused slot. Mark the chosen slot to avoid using it again. This compares values directly and respects repeated occurrences. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

Count `[1,2,2,1]` as `{1:2, 2:2}`. Read the first 2 from `[2,2]`, emit it, and reduce the remaining count to 1. Read the next 2, emit it, and reduce the count to 0.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–7 | Read both lengths, initialize scan and output indexes, and sort both input arrays. |
| 8–17 | Compare the current values. When one is smaller, advance its pointer because there is no possible equal partner later in the other sorted array. |
| 18–23 | On equality, write one copy to the already-read area of `nums1` and advance both input pointers. |
| 24–26 | Return a copy of the used output prefix. |

## Optimized implementation

Store counts for the shorter array, then scan the longer one. Whenever a value has a positive remaining count, record a match and decrement or remove that count. This approach does not reorder either input. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

With lengths m and n, the nested baseline takes O(mn) time and O(n) marks for the second array, plus the result. Sorting takes up to O(m log m+n log n), followed by an O(m+n) scan. The map solution takes expected O(m+n) time and O(min(m,n)) auxiliary space for the map and bounded output buffer.

## Explanation of why the algorithm works

For each value, a successful match consumes a slot from both inputs. The map begins with the shorter input's occurrences. Reading every occurrence in the other input consumes exactly one count whenever one is available. The total is therefore the smaller count for that value.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,2,2,1]`, `[2,2]` | `[2,2]` | Two copies can both survive |
| `[4,9,5]`, `[9,4,9,8,4]` | `[4,9]` | Output order is unrestricted |
| `[1]`, `[2]` | `[]` | No match |
| `[7,7,7]`, `[7]` | `[7]` | Limited by the smaller count |
| `[0,1,0,2]`, `[0,0,0,2]` | `[0,0,2]` | Zero and several duplicated values |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Using a set loses repeated matches.
- Reusing one input slot overcounts.
- Comparing exact output order in tests rejects valid results.

## Interview follow-up questions

- **What if both inputs are already sorted?** Use the two-pointer scan directly.
- **What if one sorted input is on disk?** Stream it while keeping counts for the smaller input in memory, if it fits.

## Related practice problems

- [Intersection of Two Arrays](https://leetcode.com/problems/intersection-of-two-arrays/) (Easy) reports each shared value only once.
- [Ransom Note](https://leetcode.com/problems/ransom-note/) (Easy) also consumes per-character counts.

## Quick revision notes

- Return min(count in each input) copies.
- Consume one count for each match.
