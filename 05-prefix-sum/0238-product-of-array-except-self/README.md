# 238. Product of Array Except Self — Medium

[LeetCode problem](https://leetcode.com/problems/product-of-array-except-self/)

## Beginner-friendly problem explanation

Return one product for every input position. At index i, multiply everything except the value sitting at i. Exclude by position, even if other positions hold an equal number. The problem disallows division, and multiplication must work when zeros appear.

```text
nums:   [1, 2, 3, 4]
index:       ^        skip the 2
left:    1            right: 3 × 4
answer at index 1: 1 × 12 = 12
```

## Prerequisite concepts

- A prefix is the part before a position. A suffix is the part after it.
- Use 1 for the product of an empty stretch so multiplying by it leaves the other side unchanged.
- An exclusive prefix or suffix leaves out the current index.

## Progressive hints

1. How would you find the answer for just one index?
2. Can you reuse products from a left-to-right scan?
3. What is missing after the left pass?
4. Could the answer array hold the first pass so only one extra running value is needed?

## Brute-force implementation with detailed comments

Visit each output index and multiply all input entries except the one at that index. The direct nested loops handle zeros without special cases, but repeat nearly all their work. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[1,2,3,4]`, the first pass writes `[1,1,2,6]`, multiplying after each write. The right pass sees right products 1, 4, 12, and 24 in that order, changing the answer from right to left to `[24,12,8,6]`.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–6 | Measure the input length and allocate left, right, and result arrays. |
| 8–9 | Set the empty left and right products at the two edges to 1. |
| 11–13 | At index i, extend the preceding prefix by multiplying by the value at i−1. |
| 14–16 | Walk backward to build the suffix using the value at i+1. |
| 17–23 | Combine the two exclusive products for each index and return the result. |

## Optimized implementation

Write exclusive left products directly into the result. Then walk from the end with a running right product and multiply it into each result before including that index's value. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The baseline performs n(n−1) multiplications: O(n²) time. The original and optimized versions do a constant number of passes, taking O(n) time. The two extra arrays in the original use O(n) auxiliary space. The optimized method uses O(1) beyond the required output.

## Explanation of why the algorithm works

For each i, the positions before i and after i form disjoint groups that cover exactly the permitted inputs. A running product holds the correct exclusive group because it is copied or used before multiplying by `nums[i]`. Their product therefore excludes just the intended item.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,2,3,4]` | `[24,12,8,6]` | Products on both sides |
| `[-1,1,0,-3,3]` | `[0,0,9,0,0]` | One zero affects every other position |
| `[0,2,0]` | `[0,0,0]` | Two zeros |
| `[-2,4]` | `[4,-2]` | Two elements and a negative |
| `[1,1,1]` | `[1,1,1]` | One is the multiplication identity |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Writing the running product after multiplying includes the position that should be skipped.
- Dividing by the current value breaks on zero and violates the prompt.
- Using 0 as the empty product wipes out edge answers.

## Interview follow-up questions

- **Why does one zero leave one possible nonzero output?** Only the product that skips that zero can avoid multiplying by it.
- **How would you count large products safely?** Define how to handle overflow, or use a larger numeric representation if the problem allows it.

## Related practice problems

- [Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) (Easy) compares exclusive left and right sums.
- [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) (Medium) tracks products with negatives and zeros.

## Quick revision notes

- Combine exclusive left and right products.
- Initialize empty products to 1 and update after using them.
