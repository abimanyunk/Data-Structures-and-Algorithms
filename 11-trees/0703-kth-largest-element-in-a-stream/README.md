# 703. Kth Largest Element in a Stream — Easy

[LeetCode problem](https://leetcode.com/problems/kth-largest-element-in-a-stream/)

## Beginner-friendly problem explanation

Create an object that remembers a growing stream of numbers. Every call to `add` appends a number and must return the k-th largest number seen so far, counting duplicates. For k=3, the values `8,5,4,3,2` have third largest 4.

```text
k=3, keep the three largest: [4,5,8]
add 10 -> candidates [4,5,8,10]
drop smallest -> [5,8,10] -> answer 5
```

## Prerequisite concepts

- The k-th largest is the smallest value among the largest k observations.
- A min-heap lets you access the smallest stored value quickly.
- A stream can grow without keeping every past value when the query needs only a bounded summary.

## Progressive hints

1. How would you answer by sorting all past values?
2. If the top k values are known, what past values can never return to that group?
3. Which value should be removed when a better one arrives?

## Brute-force implementation with detailed comments

Keep every observation. Sort the growing list after each addition and read position `size-k`. This is a direct reference model, but it retains past items that will never affect the answer again. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

Start with k=3 and input `[4,5,8,2]`, retaining 4, 5, 8. Adding 3 leaves the cutoff at 4. Adding 10 discards 4 and moves the cutoff to 5. Adding another 5 keeps the cutoff at 5.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–6 | Declare the object, store k, and create a min-priority queue. |
| 7–11 | Insert each initial value and remove the minimum whenever the heap grows beyond k. |
| 13–17 | Apply the same insert-and-trim rule to a newly added value, then return the minimum retained value. |
| 18–24 | Close the class. The comment shows how the judge invokes it. |

## Optimized implementation

Keep only the k biggest values in a min-heap, like the original. If the heap already has k values and the new one cannot improve the cutoff, skip the insertion. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

If t observations have been stored, repeated sorting costs up to O(t log(t+1)) time per addition and O(t) space. Initializing the heap with m values takes O(m log(k+1)) time. Each later addition costs O(log(k+1)) in the worst case and the heap uses O(k) space.

## Explanation of why the algorithm works

Once the heap has k values, any new value no greater than its minimum cannot replace a better-ranked observation. A larger value belongs in the top k, and removing the smallest preserves exactly k of the best values. The returned minimum therefore has the required rank, including when values tie.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `3`, `[4,5,8,2]`, `3` | `4` | A small addition changes nothing |
| `3`, `[4,5,8,2]`, `10` | `5` | A large addition displaces the previous cutoff |
| `1`, `[]`, `0` | `0` | First value on an empty stream |
| `2`, `[5]`, `5` | `5` | Equal occurrences count separately |
| `2`, `[-4,-3]`, `-2` | `-3` | Negative values are ordered normally |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). A shared-object test also sends five additions through one stream and checks each rank.

## Common beginner mistakes

- Using a max-heap removes the largest value instead of the least useful retained one.
- Treating repeats as one value changes the requested rank.
- Using index k in zero-based sorted order is off by one.

## Interview follow-up questions

- **What if k can increase later?** Discarded values may matter again, so a fixed-size summary cannot recover them.
- **What if you need the k-th smallest?** Keep a max-heap of the smallest k values.

## Related practice problems

- [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) (Medium) answers the rank for a fixed array.
- [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) (Hard) maintains two halves.

## Quick revision notes

- Store only the top k occurrences.
- Read the smallest retained value.
