# 731. My Calendar II — Medium

[LeetCode problem](https://leetcode.com/problems/my-calendar-ii/)

## Beginner-friendly problem explanation

Build a calendar that allows at most two simultaneous accepted events. Reject a new booking only when it would make three events active at the same time. A booking has a start that is included and an end that is excluded. A rejected booking must not affect later requests.

```text
A: [10--------20)
B:      [15--------25)
C:         [17--19)     reject: C lies inside the A+B overlap
```

## Prerequisite concepts

- A half-open interval excludes its end, so touching boundaries are safe.
- A sweep tracks starts as +1 and ends as −1. Accumulating those changes gives the active count.
- A segment tree stores coverage statistics over ranges and can update a time interval without visiting each slot.

## Progressive hints

1. If you marked every accepted time range, where would a third booking be illegal?
2. How can a sweep detect the greatest active count?
3. Can a tree add one to a complete range without walking through all its individual slots?

## Brute-force implementation with detailed comments

The baseline tentatively inserts endpoint deltas, sweeps all endpoints in order, and rolls back if the active count exceeds two. The attempted request is kept only after the sweep succeeds. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

Book `[10,20)` and `[15,25)`. The active count reaches 2 across `[15,20)`. Tentatively add `[17,19)`, causing a count of 3 there. Reject and restore the old coverage. `[25,30)` can still be accepted because it only touches the second event.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–10 | Define an Event with a start and end. |
| 12–19 | Keep accepted events and the intersections where two events already overlap. |
| 21–27 | Reject if a requested interval intersects any part that already has two events. |
| 29–39 | Intersect the request with every accepted event, save newly double-booked ranges, and accept the request. |
| 41–49 | Use half-open overlap and intersection formulas. |
| 50–61 | Close the class and describe judge calls. |

## Optimized implementation

Use a dynamic segment tree over integer time slots. Add one for every slot in `[start,end)`, then check the root maximum. If that maximum exceeds two, subtract one from the same range. Allocate tree nodes only where requests touch. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

With m accepted events, the sweep scans O(m+1) endpoints per request and stores O(m) endpoints. The original scans O(m) event and overlap records per request: each accepted interval can start an overlap with at most one other already-active interval, because triple coverage never succeeds. The dynamic tree takes O(log U) time per update or rollback for coordinate range U and allocates O(log U) nodes per operation as an upper bound.

## Explanation of why the algorithm works

Each range increment adds exactly one event to each included unit slot. A node records a uniform change for its full range plus the largest child coverage, so the root is the global maximum. A maximum above two means at least one slot has a triple booking. Subtracting the same increment restores the earlier coverage values, even if bookkeeping nodes remain allocated.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `10`, `20` | `true` | First booking in an empty calendar |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). Beyond the fixed sequence, the harness checks 4,200 requests against direct slot counts and tests the upper time boundary.

## Common beginner mistakes

- Treating the end as inclusive can reject adjacent events incorrectly.
- Failing to undo a rejected booking corrupts all later coverage.
- Recording overlap ranges before confirming acceptance can leave an invalid double booking behind.

## Interview follow-up questions

- **Support cancellations?** Subtract coverage only for a known accepted interval.
- **Allow a configurable maximum?** Compare the root maximum with that limit instead of two.

## Related practice problems

- [My Calendar I](https://leetcode.com/problems/my-calendar-i/) (Medium) forbids any overlap.
- [My Calendar III](https://leetcode.com/problems/my-calendar-iii/) (Hard) reports the largest overlap count.

## Quick revision notes

- Reject only when coverage reaches three.
- Rollback on failure and keep ends exclusive.
