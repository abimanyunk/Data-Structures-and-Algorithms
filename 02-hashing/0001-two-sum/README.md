# 1. Two Sum — Easy

[LeetCode problem](https://leetcode.com/problems/two-sum/) · Array, Hash Table

The original submission was accepted on 2024-07-27 at 18:22:20 UTC (ID 1335396540). The other implementations and explanations are AI-authored educational material, not additional accepted submissions.

## Beginner-friendly problem explanation

Given an integer array and a target, find two distinct positions whose values add up to the target. Return the positions (indices), not the values. The problem guarantees exactly one valid pair, and either order of indices is allowed. For `[2,7,11,15]` and target `9`, the answer is `[0,1]` because `2+7=9`. Indexing begins at zero. Two equal values are allowed if they occupy different positions.

```text
index      0      1      2      3
value    [ 2 ]  [ 7 ]  [11 ]  [15 ]
           |      |
           +--+---+
              2 + 7 = 9 -> return [0, 1]
```

Think of choosing two items that exactly fit a budget. After picking the 2-unit item, you need a 7-unit item to reach 9. The answer tells you where those items sit on the shelf. There can be up to 10,000 values, so repeatedly searching the whole shelf can become expensive. Values and targets can each range from −1 billion to 1 billion.

## Prerequisite concepts

- Arrays: `nums[i]` reads the value at index `i`; `nums.length` is the number of elements.
- Loops: a nested loop enumerates combinations of indices.
- Conditions: `==` compares integer values; `&&` requires both conditions to hold.
- HashMap: a key-value structure that supports expected constant-time lookup and insertion. Here keys are values and stored values are indices.
- Big-O: describes how work or storage grows with input size, not exact elapsed time.

## Progressive hints

1. What would you do manually if there were only three numbers?
2. Fix one index and search for its partner using another loop.
3. Can you avoid checking the same pair twice by restricting the second index?
4. If the current value is `x`, the required partner is `target-x`.
5. Remember earlier values and their indices so that finding a partner does not require another scan.

## Brute-force implementation with detailed comments

[Full Java implementation](brute-force/Solution.java)

```java
class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Choose the first index.
        for (int i = 0; i < nums.length; i++) {
            // Only consider later indices: no self-pairs or duplicate pairs.
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j}; // Return indices, not values.
                }
            }
        }
        return new int[0]; // Unreachable under the problem guarantee.
    }
}
```

The outer loop selects a first position. The inner loop begins at `i+1` so it never reuses that position or checks a pair already considered. Return immediately when a sum matches.

## Step-by-step dry run

Input `[3,2,4,8]`, target `6`.

With `i = 0`, keep the first position fixed while `j` walks from 1 through 3. After those checks fail, move `i` to 1 and start `j` at 2.

| Step | i | j | Values | Sum | Action |
|---|---:|---:|---|---:|---|
| 1 | 0 | 1 | 3, 2 | 5 | Continue |
| 2 | 0 | 2 | 3, 4 | 7 | Continue |
| 3 | 0 | 3 | 3, 8 | 11 | Continue |
| 4 | 1 | 2 | 2, 4 | 6 | Return [1,2] |

## Original accepted code, unchanged

[Original Java source](original/Solution.java) · [Submission metadata](metadata.json)

```java
class Solution {
    public int[] twoSum(int[] nums, int target) {
        int arr[] = new int[2];
        for(int i = 0; i < nums.length;i++){
            for(int j = 0;j < nums.length;j++){
                if(i != j && target == nums[i] + nums[j]){
                    arr[0] = i;
                    arr[1] = j;
                    return arr;
                }
            }
        }
        return arr;
    }
}
```

## Line-by-line explanation of your code

| Line | Meaning |
|---|---|
| 1 | Declares the class expected by the judge. |
| 2 | Accepts an integer array and target, returns an integer array. |
| 3 | Allocates two result slots, initially zero. |
| 4 | Iterates over every possible first index. |
| 5 | Iterates over every possible second index, starting from zero each time. |
| 6 | Rejects self-pairs, then checks the sum against the target. Short-circuit evaluation skips the sum when indices match. |
| 7 | Stores the first matching index. |
| 8 | Stores the second matching index. |
| 9 | Returns immediately; no further search is needed. |
| 10–12 | Close the conditional and both loops. |
| 13 | Returns the default array if no pair exists; this path is unreachable for valid problem inputs. |
| 14–15 | Close the method and class. |

Your code is correct under the problem guarantee. Starting `j` at zero creates redundant checks; the improved brute-force version removes them without changing asymptotic complexity.

## Optimized implementation

Rearrange `x+y=target` into `y=target-x`. Scan left to right, keeping a map of earlier values to indices. Look up the complement before inserting the current value, which prevents using the same index twice.

[Full Java implementation](optimized/Solution.java)

```java
import java.util.HashMap;
import java.util.Map;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Remember values and their indices from earlier iterations.
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            // Look up the partner before inserting the current element.
            if (seen.containsKey(need)) {
                return new int[]{seen.get(need), i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }
}
```

| i | Current | Needed | Map before lookup | Action |
|---:|---:|---:|---|---|
| 0 | 3 | 3 | empty | Store 3→0 |
| 1 | 2 | 4 | 3→0 | Store 2→1 |
| 2 | 4 | 2 | 3→0, 2→1 | Return [1,2] |

## Time and space complexity derivation

Let n be the array length. Your original nested loops have at most n² iterations; even with early return, a valid pair can occur near the end of the scan. The improved brute force considers at most (n−1)+(n−2)+...+1 = n(n−1)/2 pairs. Both are O(n²) worst-case time and O(1) auxiliary space, since only a fixed number of indices and result slots are stored. The HashMap approach performs at most n lookups and n insertions, each expected amortized O(1) under ordinary hashing assumptions, so expected time is O(n). The map may hold up to n distinct values, giving O(n) auxiliary space.

## Explanation of why the algorithm works

Brute force: every distinct pair has a smaller index i and larger index j. The loop visits every such pair exactly once unless it already finds the answer. It returns only when the sum equals the target, so it is sound and complete.

HashMap invariant: before iteration i, the map contains an earlier index for every distinct value in positions 0 through i−1. Initially it is empty, and inserting the current value preserves this invariant. For the guaranteed pair p<q, if no answer has been returned before q, the complement at q is nums[p], which is present in the map. Any returned index comes from an earlier position and has the required value, so the answer is valid.

## Edge cases and test cases

| Input | Target | Expected | Why |
|---|---:|---|---|
| [2,7,11,15] | 9 | [0,1] | Basic pair |
| [3,2,4,8] | 6 | [1,2] | Skip initial candidates |
| [3,3] | 6 | [0,1] | Equal values at distinct indices |
| [-3,4,3,90] | 0 | [0,2] | Negative value |
| [0,4,3,0] | 0 | [0,3] | Repeated zero |
| [1,2] | 3 | [0,1] | Minimum valid length |

The [cases](tests/cases.json) and [Java test runner](tests/Test.java) cover all six inputs above. Run `python3 scripts/check_java_guides.py 02-hashing/0001-two-sum` from the repository root to compile each implementation separately and run its tests.

## Common beginner mistakes

- Returning values rather than indices.
- Reusing the same index when target equals twice the current value.
- Inserting into the map before checking the complement.
- Sorting the input and losing the original indices.
- Assuming values are positive; zero and negatives also work.

## Interview follow-up questions

- Why does j start at i+1? It eliminates self-pairs and duplicate unordered pairs.
- What if the array is sorted? Two pointers can find a pair in O(n) time and O(1) auxiliary space.
- What if there is no valid pair? Define an explicit failure return or exception; the original problem guarantees a pair.
- What if all pairs are required? Store multiple indices per value and account for output size.

## Related practice problems

- [167. Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) — sorted input and two pointers.
- [15. 3Sum](https://leetcode.com/problems/3sum/) — extend pair search to triples.
- [18. 4Sum](https://leetcode.com/problems/4sum/) — extend to quadruples and handle duplicates.

## Quick revision notes

- Return indices, not values.
- Brute force: enumerate pairs with j>i, O(n²) time, O(1) space.
- Hashing: complement = target − current; lookup before insert, expected O(n) time and O(n) space.
- Pattern recognition: when a pair must satisfy a sum and the input is unsorted, consider complement lookup.
