# 88. Merge Sorted Array — Easy

[LeetCode problem](https://leetcode.com/problems/merge-sorted-array/)

## Beginner-friendly problem explanation

Two arrays already have sorted values. The first has m real values followed by n available slots. Merge the n values from the second into the first array, keeping every duplicate and maintaining sorted order. Ignore the placeholder slots when reading the first source.

```text
nums1: [1 2 3 | _ _ _]    nums2: [2 5 6]
              i     write                  j starts on 6
fill from the right: 6, then 5, then 3, ...
final:  [1 2 2 3 5 6]
```

## Prerequisite concepts

- A sorted array's largest remaining item is at its right end.
- `m` and `n` tell which positions contain actual input values.
- Filling spare space from the right avoids overwriting unread values on the left.

## Progressive hints

1. What would happen if you copied nums2 into the free space and sorted everything?
2. Which two values can become the last item of the merged array?
3. How can you choose the rightmost result without disturbing the values you still need?

## Brute-force implementation with detailed comments

Copy the second array into the available tail slots and sort the whole first array. This matches the original strategy and is a good baseline before exploiting the two sorted inputs. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[1,2,3,_,_,_]` and `[2,5,6]`, compare 3 with 6 and place 6 at index 5. Then place 5 at index 4. Compare 3 with 2, place 3 at index 3, and move the first pointer left. Finish by writing the remaining 2 from the second source. The remaining first-source prefix is already in place.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–2 | Declare the in-place method and receive both counts. |
| 3–5 | Copy each value from `nums2` into a free slot starting at `m`. |
| 6–8 | Sort the combined values in the first array and return by mutating it. |

## Optimized implementation

Use three indexes: the last real value of each source and the last destination slot. Place the larger available value and move the corresponding source index backward. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For N=m+n, copying takes O(N) time and comparison sorting can take O(N log N); sorting workspace depends on the library implementation. The direct merge decides one position per iteration, takes O(m+n) time, and uses O(1) auxiliary space.

## Explanation of why the algorithm works

The largest remaining value must be at one of the two source ends. Put it at the last free position. While the second source still has entries, that destination is to the right of the unread first-source prefix, so no unread item is destroyed. If the second source is exhausted, the first prefix is already in its correct position.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,2,3,0,0,0]`, `3`, `[2,5,6]`, `3` | `[1,2,2,3,5,6]` | Values interleave |
| `[1]`, `1`, `[]`, `0` | `[1]` | Second source is empty |
| `[0]`, `0`, `[1]`, `1` | `[1]` | First source is empty |
| `[4,5,6,0,0,0]`, `3`, `[1,2,3]`, `3` | `[1,2,3,4,5,6]` | Copy the entire second source |
| `[-1,0,0]`, `2`, `[-1]`, `1` | `[-1,-1,0]` | A real zero and a placeholder are distinct positions |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Starting at `nums1.length-1` for the first source reads placeholders.
- Merging left to right without a buffer can overwrite unread input.
- Stopping when the first source ends may leave some second-source values uncopied.

## Interview follow-up questions

- **What if neither array has extra capacity?** Write into a new result array using front-to-back merge.
- **How would stability affect ties?** When writing backward, select the second source on ties if the first should appear earlier.

## Related practice problems

- [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) (Easy) applies the same selection rule to nodes.
- [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) (Hard) selects among many sources.

## Quick revision notes

- Fill from the right using the largest available value.
- Stop when nums2 is exhausted.
