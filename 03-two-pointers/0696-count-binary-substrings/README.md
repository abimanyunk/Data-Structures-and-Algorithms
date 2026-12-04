# 696. Count Binary Substrings — Easy

[LeetCode problem](https://leetcode.com/problems/count-binary-substrings/)

## Beginner-friendly problem explanation

Count contiguous substrings containing the same number of zeroes and ones, with all zeroes together and all ones together. For example, `0011` and `01` are valid, but `0101` is not valid as one substring. Count repeated occurrences at different positions.

```text
runs: [000] [11]
               boundary after the third 0
valid:   [0011], [01]   -> min(3,2) = 2
```

## Prerequisite concepts

- A run is a maximal group of equal neighboring characters.
- Each valid substring crosses exactly one boundary between opposite runs.
- If run lengths are a and b, the number of equal-size choices is `min(a,b)`.

## Progressive hints

1. For one zero-to-one boundary, how many pairs fit on both sides?
2. Could you expand outward from each change until one run ends?
3. Can you obtain the same count using only the lengths?

## Brute-force implementation with detailed comments

At each changing boundary, grow equal-length halves outward while the left side keeps the left digit and the right keeps the right digit. Count each successful expansion. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `00110011`, the run lengths are `2,2,2,2`. The three boundaries each contribute two substrings, so the total is 6.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–3 | Start the answer and previous-run length at zero. The initial current run has one character. |
| 5–9 | Extend the current run on equal neighbors; otherwise make it the previous run and restart. |
| 11–12 | When the current length fits in the previous run, count one substring ending at this position. |
| 13–15 | Return the number counted. |

## Optimized implementation

Keep just the previous and current run lengths. When one run ends, add the minimum of these adjacent lengths. Add the final boundary's contribution after the scan. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The boundary-expansion method is also O(n): each run of length r supplies at most r expansions to each of its two boundaries, for at most 2n expansions overall. The original and optimized versions scan in O(n) time and use O(1) auxiliary space. The optimized run method counts a whole boundary in one addition.

## Explanation of why the algorithm works

Any valid substring has one transition and takes the same number t of symbols from each of its two neighboring runs. Every t from 1 through their smaller length creates exactly one substring. No other t fits, and each substring belongs to exactly one boundary, so summing the minima is exact.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"00110011"` | `6` | Several equal adjacent runs |
| `"10101"` | `4` | Each run has length one |
| `"000"` | `0` | No boundary |
| `"00011"` | `2` | The smaller neighboring run limits pairs |
| `"0"` | `0` | One character cannot form a pair |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Counting equal zeros and ones without checking grouping includes alternating substrings.
- Using the larger run length counts expansions that run out on the other side.
- Forgetting the final pair of runs undercounts.

## Interview follow-up questions

- **Return the substrings too?** Emit each boundary's allowed t with its start and end; the output itself then needs extra work.
- **What if the runs need a 2:1 ratio?** Adjust the bound so one side supplies twice as many symbols.

## Related practice problems

- [Max Consecutive Ones](https://leetcode.com/problems/max-consecutive-ones/) (Easy) measures a single kind of run.
- [Count Number of Homogenous Substrings](https://leetcode.com/problems/count-number-of-homogenous-substrings/) (Medium) counts substrings wholly inside one run.

## Quick revision notes

- Each opposite-run boundary contributes its shorter length.
- Keep only two run lengths at a time.
