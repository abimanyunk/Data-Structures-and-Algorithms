# 15. 3Sum — Medium

[LeetCode problem](https://leetcode.com/problems/3sum/) · Sorting · Two pointers

## Beginner-friendly problem explanation

Find every group of three values whose sum is zero. Each group uses three different positions. Equal values can appear in a group when the array has enough copies. Return a group of values only once, even when several position choices create it. For example, `[-2,0,0,2,2]` gives one group, `[-2,0,2]`.

```text
sorted:    -4   -1   -1    0    1    2
                 A    L              R
              anchor + left + right = 0
                 -1   + -1   +   2  = 0
```

The input can have up to 3,000 values, so inspecting every possible triple can be expensive.

## Prerequisite concepts

- Three indexes can point to equal values. `i < j < k` makes the positions distinct even when those values match.
- Sorting puts equal values next to each other. It also makes later values no smaller than earlier ones.
- A set stores unique keys. A sorted, three-element Java list can serve as a key for one value group.

## Progressive hints

1. How would you list all triples without using one position twice?
2. Given groups `[2,-1,-1]` and `[-1,2,-1]`, how could you represent both the same way?
3. Fix one value. Can you reduce the remainder to finding a pair with a particular sum?
4. In sorted order, what must happen to the pair sum when the left pointer moves right?
5. Which equal values can you skip after recording a match?

## Brute-force implementation with detailed comments

The [three-loop Java version](brute-force/Solution.java) uses one loop for each position. It sorts the three values of each match and puts the resulting list into a set. Sorting just three items is constant work. The set removes duplicates caused by different positions yielding the same values.

## Step-by-step dry run

Sort `[-1,0,1,2,-1,-4]` to get `[-4,-1,-1,0,1,2]`.

| Anchor | Left value | Right value | Total | Decision |
|---:|---:|---:|---:|---|
| −4 | −1 | 2 | −3 | Increase left |
| −4 | −1 | 2 | −3 | Increase left |
| −4 | 0 | 2 | −2 | Increase left |
| −4 | 1 | 2 | −1 | Increase left. The pointers meet. |
| −1 | −1 | 2 | 0 | Record `[-1,-1,2]` and move both pointers |
| −1 | 0 | 1 | 0 | Record `[-1,0,1]` and move both pointers |

Skip the second copy of −1 as an anchor. With anchor 0, the remaining pair gives 3. Shrinking the right pointer ends that scan. The result contains the two recorded groups.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json). The local harness supplies [standard library imports](tests/java-imports.txt) in a temporary copy, preserving the archived file.

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Define the method, create the result list, and sort the input array in place. |
| 6–9 | Consider one anchor `i` at a time. Skip repeated anchor values because that earlier scan already handled them. |
| 11–12 | Begin the pair search just after the anchor and at the last position. |
| 14–15 | While there are two distinct pair positions, add their values to the anchor. |
| 17–18 | If the sum is too large, move the right index to a value no greater than its old value. |
| 19–20 | If too small, move the left index to a value no smaller than its old value. |
| 21–23 | On a match, store the three values and move the left index. |
| 25–27 | Skip repeated left values to avoid emitting the same triplet. In this implementation the first increment stays at or before `k`. Checking the bounds first is clearer. |
| 28–30 | Finish the branch, the pair scan, and the anchor scan. |
| 31–33 | Return the collected groups and close the method and class. |

## Optimized implementation

The [sorted two-pointer version](optimized/Solution.java) sorts a copy to preserve input order. For each distinct anchor, scan the suffix with two indexes. After a match, move both indexes past the matching values. Stop choosing anchors once the smallest remaining value is positive because three positive numbers cannot sum to zero.

## Time and space complexity derivation

For `n` values, the baseline tries `n(n-1)(n-2)/6` triples. With expected constant-time set operations on fixed-length keys, its expected time is `O(n³)` and it needs `O(k)` extra space for the set of `k` distinct results.

The two-pointer scan moves at least one index every iteration. Each anchor uses at most `n-1` moves, and there are at most `n` anchors. The resulting `O(n²)` search dominates sorting. The optimized version copies `n` integers, giving `O(n)` auxiliary space including sorting workspace on the tested JDK. For the original, the scan uses constant working space and the in-place array sort's workspace depends on the JDK. Both versions store `O(k)` output.

## Explanation of why the algorithm works

Fix an anchor. If even the largest available right value makes the sum too small with the current left value, a smaller right value cannot fix it. Discard that left index. If the current smallest left value makes the sum too large with the right value, discard that right index for the symmetric reason.

On a match, the anchor and either matched value determine the third value, so equal copies can only produce the same value triple. Skip those copies. A repeated anchor cannot offer a new suffix pair because its suffix is contained in the preceding equal anchor's suffix. Thus the scan finds every valid value group once.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[0,0,0,0]` | `[[0,0,0]]` | Duplicate triplets collapse |
| `[-2,1,1]` | `[[-2,1,1]]` | Distinct positions can hold equal values |
| `[0,1,1]` | `[]` | No solution |
| `[-2,0,0,2,2]` | `[[-2,0,2]]` | Repeated values at both pointers |
| `[-100000,0,100000]` | `[[-100000,0,100000]]` | Values at the limits |

The [cases](tests/cases.json) and [Java harness](tests/Test.java) also compare every array of lengths 3–6 over −2 through 2 with exhaustive enumeration. The harness detects duplicate groups separately from missing groups.

## Common beginner mistakes

- Returning indexes instead of the three values.
- Putting raw Java arrays in a set and expecting element-by-element deduplication.
- Skipping every repeated value before checking the number of available positions. That would lose `[0,0,0]`.
- Moving left when the sum is too large, which can only keep or increase the sum.

## Interview follow-up questions

- **How would you target a nonzero sum?** Compare against the target and reconsider early stopping when all remaining values are positive.
- **What if you must return original indexes?** Keep indexes with the values and define whether repeated value groups or repeated index triples count.
- **Can you avoid sorting?** Fix an anchor and use hash lookup for the remaining pair. You still need a way to deduplicate value triples.

## Related practice problems

- [Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) (Medium) is the sorted pair search inside each anchor step.
- [3Sum Closest](https://leetcode.com/problems/3sum-closest/) (Medium) keeps the smallest distance to a target as pointers move.
- [4Sum](https://leetcode.com/problems/4sum/) (Medium) fixes two values before searching for the remaining pair.

## Quick revision notes

- Return distinct value triples using three different positions.
- Sort, fix one anchor, and search its suffix with two pointers.
- A small sum moves left rightward. A large sum moves right leftward.
- Skip duplicate values only when the corresponding choice has already been covered.
