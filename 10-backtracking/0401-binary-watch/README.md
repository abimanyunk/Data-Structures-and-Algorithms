# 401. Binary Watch — Easy

[LeetCode problem](https://leetcode.com/problems/binary-watch/)

## Beginner-friendly problem explanation

A watch uses four binary lights for hours and six for minutes. Each lit light contributes its printed weight. Return every valid time with exactly the requested number of lights on. Hours range from 0 through 11. Minutes range from 0 through 59 and must be formatted with two digits.

```text
hours:    [8] [4] [2] [1]
                          one lit hour-1 LED gives 1:00
minutes:  [32] [16] [8] [4] [2] [1]
                                      one lit minute-1 LED gives 0:01
```

## Prerequisite concepts

- A binary digit equal to 1 corresponds to a lit LED.
- `Integer.bitCount` gives the number of 1 bits in an integer.
- The hour and minute values are independent, but their lit counts add together.

## Progressive hints

1. How many valid hour/minute pairs could you check directly?
2. How do the two bit counts tell you the number of lit LEDs?
3. Can you choose the lit positions first and prune invalid times as you build them?

## Brute-force implementation with detailed comments

Enumerate every legal time and count the lit bits in its two values. This matches the accepted original and is a small, predictable search for a real watch. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For one light, the hour row contributes `1:00`, `2:00`, `4:00`, or `8:00` with all minute lights off. If the hour is zero, the lit minute gives `0:01`, `0:02`, `0:04`, `0:08`, `0:16`, or `0:32`.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–3 | Declare the method and initialize the result list. |
| 4–5 | Enumerate every legal hour and minute. |
| 6–8 | Add their bit counts. When the total matches, format with a two-digit minute and save it. |
| 9–13 | Finish the loops and return all matches. |

## Optimized implementation

Choose exactly the requested number of LED positions in increasing index order. Stop if a partial hour or minute sum is out of range or too few positions remain. This is a pruned alternative suited to requests with few turned-on lights. The original stays simpler for the fixed watch. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The direct scan checks 12×60 times, with constant work per check apart from writing formatted results. With B LEDs and t lights to choose, the recursive search visits eligible partial combinations and can take O(2^B) time in a generalized model. It uses O(B) stack space. Here B=10 is fixed, so both have constant bounds apart from output.

## Explanation of why the algorithm works

Every valid clock pair has exactly one binary representation. The direct scan checks it once. In the selection method, choosing LEDs in increasing index order visits each set once. A partial sum that exceeds a legal bound cannot become valid after adding more positive weights, so pruning is safe.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `0` | `["0:00"]` | All LEDs off |
| `1` | `["0:01","0:02","0:04","0:08","0:16","0:32","1:00","2:00","4:00","8:00"]` | A light can belong to either row |
| `8` | `["11:31","11:47","11:55","11:59","7:31","7:47","7:55","7:59"]` | Largest feasible number of lit LEDs |
| `9` | `[]` | No valid clock reading |
| `10` | `[]` | All lights produces an invalid time |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). The harness also enumerates every ten-LED pattern and checks the complete result for each possible light count.

## Common beginner mistakes

- Formatting minute 1 as `1` instead of `01` violates the output format.
- Hour 12 and minute 60 are invalid even if their bit counts match.
- Letting recursion revisit an earlier LED creates duplicate configurations.

## Interview follow-up questions

- **Could bit count be computed manually?** Repeatedly clear the lowest set bit with `value &= value-1`.
- **What if a watch has more lights?** Compare the number of valid times against the number of candidate light subsets before choosing a strategy.

## Related practice problems

- [Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) (Easy) isolates the bit counting.
- [Combinations](https://leetcode.com/problems/combinations/) (Medium) chooses fixed-size sets without time limits.

## Quick revision notes

- Hours 0–11; minutes 0–59.
- Count set bits or choose LED positions.
