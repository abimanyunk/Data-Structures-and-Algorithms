# 502. IPO — Hard

[LeetCode problem](https://leetcode.com/problems/ipo/)

## Beginner-friendly problem explanation

Choose at most k distinct projects to maximize your final capital. A project's capital requirement is a threshold that your current balance must meet, not an amount to subtract. Completing a project adds its profit. Profits are nonnegative, so finishing a project never makes an affordable project unavailable.

```text
capital = 0: [require 0, profit 1] is available
pick profit 1 -> capital = 1
capital = 1: [require 1, profit 2] and [require 1, profit 3]
pick profit 3 -> capital = 4
```

## Prerequisite concepts

- A min-heap retrieves the smallest requirement.
- A max-heap retrieves the largest available profit.
- Each project has independent requirement and profit values; selecting it consumes one of the k choices.

## Progressive hints

1. What can you do when none of the remaining projects is affordable?
2. If several are affordable now, which gives the most capital before the next choice?
3. How can you find newly affordable projects without scanning every remaining one?

## Brute-force implementation with detailed comments

On each step, scan all unused projects and choose the largest profit whose capital requirement is met. The strategy is the same as the faster version, but each selection does a fresh scan. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For profits `[1,2,3]`, requirements `[0,1,1]`, and two choices, only the first project is initially affordable. After taking it, the balance is 1. Both remaining projects are now affordable, so take profit 3 and end at 4.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–8 | Define a project object containing profit and required capital. |
| 10–16 | Create two heaps. Put every project into the heap ordered by required capital. |
| 18–20 | For the next choice, transfer all projects now affordable to the heap ordered by profit. |
| 21–24 | Stop when there is no affordable project. Otherwise remove the largest profit and add it to the balance. |
| 26–28 | Return the final available capital. |

## Optimized implementation

Sort projects once by requirement. Move a pointer over that ordered list as the balance grows, inserting available profits into a max-heap. Each selection removes one project from that heap. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For n projects and at most t=min(k,n) selections, repeatedly scanning takes O(n(t+1)) time and O(n) flags. Both heap approaches transfer and remove each project at most once, with O(log(n+1)) work per heap operation. The sorted version also spends O(n log n) sorting, for O(n log(n+1)) total time and O(n) auxiliary space.

## Explanation of why the algorithm works

At a given balance, let G be an affordable project with the highest profit. In an optimal continuation, if G is selected later, swap it with the first project; the larger early profit leaves intervening projects affordable, and the displaced first project is still affordable when G used to run. If G is not selected, replace the first project with G. The rest still works and final capital cannot decrease. Apply this argument after each greedy choice.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `2`, `0`, `[1,2,3]`, `[0,1,1]` | `4` | Profit unlocks later choices |
| `3`, `0`, `[1,2,3]`, `[0,1,2]` | `6` | Can finish all projects |
| `2`, `0`, `[4,5]`, `[1,2]` | `0` | Nothing initially affordable |
| `1`, `3`, `[1,9,5]`, `[2,3,0]` | `12` | Maximum profit among affordable projects |
| `5`, `0`, `[0]`, `[0]` | `0` | At most k distinct projects |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). The harness also compares 600 generated inputs with a reference that tries every feasible project order.

## Common beginner mistakes

- Subtracting the requirement treats it as a price, which is not this problem's rule.
- Picking the most profitable project globally can choose an unavailable project.
- Pushing a project twice can collect its profit twice.

## Interview follow-up questions

- **What if all affordable profits are zero?** Taking one cannot unlock anything or increase the answer, so stopping is safe.
- **What if a project has prerequisites?** Requirement order alone is no longer enough to describe availability.

## Related practice problems

- [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) (Hard) also uses two ordered queues with different roles.
- [Task Scheduler](https://leetcode.com/problems/task-scheduler/) (Medium) selects the best currently eligible item.

## Quick revision notes

- Unlock by requirement; select by profit.
- Requirements are thresholds; profits are added.
