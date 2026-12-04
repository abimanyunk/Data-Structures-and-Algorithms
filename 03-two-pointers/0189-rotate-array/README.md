# 189. Rotate Array — Medium

[LeetCode problem](https://leetcode.com/problems/rotate-array/)

## Beginner-friendly problem explanation

Move the array k positions to the right, wrapping items that pass the end back to the front. Change the supplied array. The values within the moved suffix stay in the same order.

```text
start:         [1 2 3 4 | 5 6 7]
reverse all:   [7 6 5 | 4 3 2 1]
reverse parts: [5 6 7 | 1 2 3 4]
```

## Prerequisite concepts

- One full turn of n shifts restores an n-item array.
- A reversal swaps the first and last indexes, then moves inward.
- A suffix is a contiguous stretch at the end.

## Progressive hints

1. What does one right shift do to the last value?
2. What positions wrap after k shifts?
3. How does reversing everything move the chosen suffix to the front?
4. What two internal orders still need to be restored?

## Brute-force implementation with detailed comments

Do the remaining shifts one at a time after reducing k modulo the length. Each small shift saves the last value, moves all other values one slot right, and writes the saved value at index zero. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[1,2,3,4,5,6,7]` and shift 3, reverse the whole array, giving `[7,6,5,4,3,2,1]`. Reverse the first three values to get `[5,6,7,4,3,2,1]`. Reverse the final four to get `[5,6,7,1,2,3,4]`.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

The archived submission passes the listed local value checks. Its repeated-shift branch can be impractical for large inputs, as the complexity section explains.

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–5 | Allocate a length-k buffer and select a path based on whether k is smaller than the input length. |
| 6–10 | Traverse from the right, saving the last k values in their original order. The print logs each saved value. |
| 11–18 | Shift other values right as you walk backward and then copy the buffer into the first k slots. |
| 19–29 | When k is at least the length, carry out k separate one-step shifts. This path does not reduce full turns. |
| 30–45 | Close the method. The remaining commented block is an inactive earlier version. |

## Optimized implementation

Reduce k modulo the length. Reverse the entire input, then reverse the first r positions and the rest separately. This avoids repeated shifting and does not allocate an auxiliary buffer. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For n values and r = k mod n, the baseline takes O(n(r+1)) time as an upper bound and O(1) extra space. The original can take O(nk) time when k is at least n and allocates O(k) space on either path. The optimized three reversals touch O(n) values and require O(1) auxiliary space.

## Explanation of why the algorithm works

Write the original as prefix P followed by the final r entries S. Reversing the whole array gives reverse(S) followed by reverse(P). Reversing those groups individually gives S followed by P, the definition of the required rotation.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,2,3,4,5,6,7]`, `3` | `[5,6,7,1,2,3,4]` | Suffix moves to the start |
| `[-1,-100,3,99]`, `2` | `[3,99,-1,-100]` | Negative values |
| `[1,2,3]`, `4` | `[3,1,2]` | Reduce a shift larger than the length |
| `[1,2,3]`, `6` | `[1,2,3]` | Multiple full turns |
| `[7]`, `100` | `[7]` | Only one element |
| `[1,2]`, `0` | `[1,2]` | No shifts |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Forgetting modulo repeats full turns unnecessarily.
- Using length itself as a valid final index causes an out-of-bounds access.
- Reversing the wrong group lengths breaks the output order.

## Interview follow-up questions

- **Rotate left by k?** Rotate right by `(n - k % n) % n`.
- **Another in-place solution?** Follow cycles of the destination map `(i+r) % n` and track how many items have moved.

## Related practice problems

- [Rotate List](https://leetcode.com/problems/rotate-list/) (Medium) applies the same split to linked nodes.
- [Reverse String](https://leetcode.com/problems/reverse-string/) (Easy) practices the reversal step.

## Quick revision notes

- Reduce the shift first.
- Reverse all, then reverse the prefix and suffix separately.
