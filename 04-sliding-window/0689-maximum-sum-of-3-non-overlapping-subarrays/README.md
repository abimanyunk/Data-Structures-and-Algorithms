# 689. Maximum Sum of 3 Non-Overlapping Subarrays — Hard

[LeetCode problem](https://leetcode.com/problems/maximum-sum-of-3-non-overlapping-subarrays/)

## Beginner-friendly problem explanation

Choose three separate stretches of length k. They cannot share positions. Return the start indexes in increasing order so the total selected sum is greatest. When totals tie, choose the earliest first start, then the earliest second start, then the earliest third start.

```text
nums: [1 2] [1] [2 6] [7 5] [1]   k=2
take:   yes  no   yes   yes  no
starts 0,3,5   sums 3+8+12=23
```

## Prerequisite concepts

- A fixed-window sum can be updated by replacing only its outgoing and incoming value.
- If one window starts at i, the next must start at i+k or later.
- Lexicographic order compares starts from left to right, stopping at the first difference.

## Progressive hints

1. Can you compute every window sum once?
2. What would it cost to compare all ordered triples?
3. When you find the next middle start, which left windows have become eligible?
4. Can the best earlier pair be reused when considering a new right window?

## Brute-force implementation with detailed comments

Calculate all window sums once and test every legal triple of start indexes in lexicographic order. Keep the first triple that achieves the largest sum. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For the example, starts 0 through 6 have sums `[3,3,3,8,13,12,6]`. With middle start 3, the best eligible left start is 0 and best eligible right start is 5. This gives 23. Choosing the larger single window at start 4 leaves only start 6 on its right and does not improve the total.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–8 | Reject undersized input and allocate the table of window sums. |
| 9–20 | Build the first window, then slide to compute every next sum. |
| 22–25 | Store the best start at or to the left of each position, keeping the earlier index on ties. |
| 27–31 | Store the best start to the right, scanning backward and taking earlier starts on equal sums. |
| 33–42 | For each legal middle, combine the best separated left and right windows. Replace the chosen triple only if the total increases. |
| 43–44 | Close the method and class. |

## Optimized implementation

Maintain the best eligible single window and the best eligible pair while moving three aligned rolling windows. Add the third window to that best pair. A strict improvement rule retains the earliest starts on ties. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For n values the baseline makes at most O(n³) triple comparisons and uses O(n) window sums. The original and streaming methods both run in O(n) time. The original uses O(n) arrays; the streaming version tracks three sums and a constant number of start indexes, taking O(1) auxiliary space.

## Explanation of why the algorithm works

At a right start r, every legal pair ends with a middle start at most r−k. The maintained best pair includes exactly that set of candidates. Its update combines the new middle with the best eligible single, because their sums add independently. Thus every right window is evaluated against an optimal pair. Middle starts are considered in increasing order and the saved best single can only stay or move forward. With strict updates, eligible pairs and triples are considered without losing a lexicographically earlier tie.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,2,1,2,6,7,5,1]`, `2` | `[0,3,5]` | Best triple is not three adjacent windows |
| `[1,2,1,2,1,2,1,2,1]`, `2` | `[0,2,4]` | Choose lexicographically smallest tied starts |
| `[8,9,10]`, `1` | `[0,1,2]` | Exactly three width-one windows |
| `[4,4,7,7,9,9]`, `2` | `[0,2,4]` | Whole array must be used |
| `[4,1,8,2,9]`, `1` | `[0,2,4]` | Width one with gaps |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). The harness checks 600 generated arrays against independent triple enumeration, including the exact order of tied start indexes.

## Common beginner mistakes

- Picking the three largest window sums can overlap.
- Taking a window at a distance smaller than k overlaps one or more positions.
- Changing strict comparisons to greater-or-equal can replace an earlier tied answer.

## Interview follow-up questions

- **What about t windows instead of three?** Store the best totals by count and position and reconstruct with predecessor choices.
- **Why require width k?** The fixed width lets adjacent eligible starts move together and makes constant-space rolling sums possible.

## Related practice problems

- [Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) (Easy) practices one fixed window.
- [Maximum Sum of Two Non-Overlapping Subarrays](https://leetcode.com/problems/maximum-sum-of-two-non-overlapping-subarrays/) (Medium) chooses two separated windows.

## Quick revision notes

- Track best single, then best pair, then best triple.
- Slide by one and keep the earliest tie.
