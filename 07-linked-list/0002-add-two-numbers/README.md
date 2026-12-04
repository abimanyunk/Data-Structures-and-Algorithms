# 2. Add Two Numbers — Medium

[LeetCode problem](https://leetcode.com/problems/add-two-numbers/) · Linked list · Carry

## Beginner-friendly problem explanation

Each list stores one nonnegative whole number, with one digit in each node. Start at the head of the list. The first digit is the ones digit, the second is the tens digit, and the third is the hundreds digit. So `[2, 4, 3]` represents 342. Return a new list representing the sum in that same order.

```text
place       ones   tens   hundreds
342 list   [ 2 ]->[ 4 ]->[ 3 ]->null
465 list   [ 5 ]->[ 6 ]->[ 4 ]->null
              |      |      |
807 list   [ 7 ]->[ 0 ]->[ 8 ]->null
                    +1 ---->^
```

Both input lists have 1–100 nodes. Each node holds a digit from 0 through 9. The number zero can be represented by one node containing zero. A 100-digit input can exceed Java's `int` and `long` ranges. Adding one column at a time only requires working with small totals.

## Prerequisite concepts

- A linked-list node has a value and a reference to the next node. `node.next == null` says there is no next digit.
- In decimal arithmetic the places are worth 1, 10, 100, and so on. When adding `4 + 6` in the tens column, write 0 in that column and carry 1 into the hundreds column.
- In Java, integer division `17 / 10` gives 1 and remainder `17 % 10` gives 7. Use division for the carry and remainder for the digit.
- A dummy node gives the output list a temporary starting point. Keep a tail reference at the last node so you can attach a digit in one step.

## Progressive hints

1. Write down the ordinary number represented by the first list. Which digit did you read first?
2. When adding the numbers by hand, which column do you start with?
3. If a column totals 17, decide what to append today and what to save for the next column.
4. If the shorter input runs out, imagine zeros in its remaining columns.
5. If both inputs run out but there is still a carry, what should happen?

## Brute-force implementation with detailed comments

The [conversion-first Java implementation](brute-force/Solution.java) first reconstructs each number as written decimal text. Prepend each list digit to the text because every new node belongs one column farther left. Then scan both strings from right to left, performing column addition and appending each digit to the answer list.

For example, the text for `2 -> 4 -> 3` grows from `"2"` to `"42"` to `"342"`. This makes the connection to handwritten addition visible. The conversion is extra work, and repeated prepends copy the text built so far.

## Step-by-step dry run

For the conversion-first approach, `[2,4,3]` and `[5,6,4]` become `"342"` and `"465"`. Begin at index 2 of each string with carry 0.

| Column | Digits | Incoming carry | Total | Append | Carry forward | Result so far |
|---|---|---:|---:|---:|---:|---|
| Ones | 2 and 5 | 0 | 7 | 7 | 0 | `7` |
| Tens | 4 and 6 | 0 | 10 | 0 | 1 | `7 -> 0` |
| Hundreds | 3 and 4 | 1 | 8 | 8 | 0 | `7 -> 0 -> 8` |

Both string indexes are now −1 and the carry is zero. Return the node after the dummy. The result represents 807, with 7 in its ones place and 8 in its hundreds place.

## Original accepted code, unchanged

Read the [exact Java submission](original/Solution.java) and its [exported submission metadata](metadata.json). The checker verifies the source file bytes against the submission export.

## Line-by-line explanation of your code

| Original line | What happens |
|---|---|
| 1 | Defines the class the judge calls. |
| 2 | Receives the heads of the two lists and promises to return a list head. |
| 3 | Creates a dummy node named `Head`. Its zero is outside the answer. |
| 4 | Starts `Temp`, the answer tail, at the dummy. Both variables refer to the same node here. |
| 5 | Starts with no carry from a previous column. |
| 7 | Continues as long as either input has a digit or a carry remains. |
| 8 | Reads the first input's digit when present. A missing digit contributes zero. |
| 9 | Applies the same rule to the second input. |
| 11 | Combines the two digits and the carry from the previous column. |
| 12 | Saves the tens part of this sum for the following column. |
| 13 | Extracts the ones part of this sum for the current output node. |
| 15 | Attaches the new digit after the existing tail. |
| 16 | Moves the tail to the node just attached. |
| 18 | Advances the first input if its current node exists. |
| 19 | Advances the second input with the same null check. |
| 20 | Ends the loop body. The condition on line 7 decides whether another column is needed. |
| 22 | Returns the first real digit by skipping the dummy. |
| 23–24 | Close the method and class. |

## Optimized implementation

The [direct Java implementation](optimized/Solution.java) uses the same algorithm as the accepted original. Both input heads already point to the ones column, so there is no need to build decimal strings. Start each column total with the carry, add the current digit from each list if present, append `total % 10`, and recompute the carry with `total / 10`.

For `9 -> 9` plus `1`, the first total is 10. Append 0 and carry 1. The next total is again 10 because the second list has ended but the first still holds 9. Append a second 0. With both lists exhausted, the last iteration appends the remaining 1, yielding `0 -> 0 -> 1`.

## Time and space complexity derivation

Let the lists have lengths `m` and `n`. In the conversion-first version, successively prepending digits copies increasingly long strings. For a list of length `m`, the work sums to `1 + 2 + … + m`, which grows as `m²`. The second conversion costs `O(n²)`. The column scan takes at most `max(m, n) + 1` steps. The total is `O(m² + n²)` time and `O(m + n)` auxiliary space for the converted text and strings being built.

In both direct versions, each input node is visited once and at most one extra digit is written for the final carry. Time is `O(m + n)` and auxiliary space is `O(1)`. Each method separately needs `O(max(m, n))` space for the returned list.

## Explanation of why the algorithm works

Before each iteration, the answer holds the correct lower-place digits, and `carry` holds what those columns pass to the current place. Initially no columns have been processed and the carry is 0.

For each column, the total is exactly the sum of that column's digits plus its incoming carry. Dividing by 10 splits that total into a remainder for the current place and whole groups of ten to carry into the next place. Appending the remainder and keeping the quotient preserves the rule for the next iteration. A missing digit contributes zero. When both inputs and the carry are exhausted, no unprocessed column can change the result.

## Edge cases and test cases

| Written inputs | Returned list | What it exercises |
|---|---|---|
| 342 + 465 | `[7,0,8]` | A zero in the middle and a carry |
| 0 + 0 | `[0]` | One real output digit even when the sum is zero |
| 9 + 1 | `[0,1]` | Last carry creates another node |
| 9999 + 1 | `[0,0,0,0,1]` | A carry crossing the entire longer input |
| 1 + 9999 | `[0,0,0,0,1]` | The other input runs out first |
| 1000 + 0 | `[0,0,0,1]` | The zeros in the lower places stay in the result |

The [test cases](tests/cases.json) also include an input wider than a Java `long`. The [test runner](tests/Test.java) reads the matching [decimal fixtures](tests/cases.txt), checks a 100-digit carry chain, and tests all 10,000 pairs of inputs from 0 through 99. Run `python3 scripts/check_java_guides.py 07-linked-list/0002-add-two-numbers` from the repository root.

## Common beginner mistakes

- A loop with `first != null && second != null` would stop as soon as the shorter list ends, losing unprocessed digits in the other list.
- Ignoring the carry in the loop condition turns `9 + 1` into `[0]`. The remaining carry must become a separate node.
- Returning the dummy adds an extra zero in the ones place. Return the node after it.
- Parsing complete inputs as a `long` fails on sufficiently long lists even though each single digit fits in an `int`.

## Interview follow-up questions

- How would forward-order digits change the algorithm? Use stacks to get to the ones digits first, then prepend each result digit for forward-order output.
- Why can carry only be 0 or 1 here? The largest column sum is `9 + 9 + 1 = 19`, whose integer quotient by 10 is 1.
- How would base 16 work? Use digits from 0 through 15, then split each column with remainder and quotient by 16.

## Related practice problems

- [67. Add Binary](https://leetcode.com/problems/add-binary/) (Medium) uses the same carry idea with groups of two and string indexes.
- [445. Add Two Numbers II](https://leetcode.com/problems/add-two-numbers-ii/) (Medium) puts the most significant digit at the head, so the ones digit is harder to reach.
- [415. Add Strings](https://leetcode.com/problems/add-strings/) (Easy) practices decimal column addition on inputs too large for fixed-width numbers.

## Quick revision notes

- Read each head as the ones place and follow `next` toward higher places.
- Missing digits contribute zero. Keep looping while there is an input digit or a carry.
- Append `total % 10` and set `carry = total / 10`. Return `dummy.next`.
- Direct addition visits each digit once and uses constant working storage beyond the output list.
