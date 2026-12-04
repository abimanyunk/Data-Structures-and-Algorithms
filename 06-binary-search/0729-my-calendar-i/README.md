# 729. My Calendar I — Medium

[LeetCode problem](https://leetcode.com/problems/my-calendar-i/)

## Beginner-friendly problem explanation

Build a calendar that accepts a booking only if it does not overlap any accepted booking. Each event includes its start and excludes its end, written `[start,end)`. An event ending at 20 does not overlap one starting at 20.

```text
accepted: [10--------20)
rejected:        [15--------25)
allowed:               [20--------30)
```

## Prerequisite concepts

- Two half-open intervals overlap exactly when the greater start is smaller than the lesser end.
- An ordered map keeps start times in order and can find the nearest previous and next starts.
- A failed booking must leave the calendar unchanged.

## Progressive hints

1. Could you test a new event against every accepted event?
2. If existing events never overlap, which ones are closest to its start?
3. What comparison permits two events to touch at an endpoint?

## Brute-force implementation with detailed comments

Store accepted intervals in a list. For each request, scan every accepted interval and reject at the first overlap. Only append after the complete scan succeeds. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

Book `[10,20)` successfully. A request for `[15,25)` finds `[10,20)` as the predecessor and is rejected. Request `[20,30)` touches but does not overlap that event, so it is accepted. The rejected request never becomes a reference event.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–6 | Create a TreeMap from event starts to event ends. |
| 8–10 | Find the nearest start at or below the request start and the nearest start at or above it. |
| 11–15 | Only insert if the first event ends by the requested start and the new end does not exceed the next start. |
| 16–18 | Return false on a conflict. |
| 20–31 | Show the judge's construction and call pattern. |

## Optimized implementation

Check the predecessor and successor entries in a TreeMap, using the same ordered-neighbor idea as the original. A strict lower entry checks events beginning earlier, and the ceiling entry checks equal or later starts. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

With m accepted events, the list examines up to m intervals per booking, giving O(m) time. The original and optimized ordered maps use O(log(m+1)) lookup and insertion time. Both store O(m) events.

## Explanation of why the algorithm works

All accepted events are disjoint and ordered by start. Earlier events before the predecessor finish no later than its start. Later events after the successor start no earlier than it. Therefore the new interval can overlap an existing interval only if it overlaps at least one of these neighbors. Checking both preserves the disjointness invariant.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `10`, `20` | `true` | First booking in an empty calendar |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). The shared calendar sequence checks both endpoint adjacency and behavior after rejected requests.

## Common beginner mistakes

- Rejecting equality between an end and a start treats half-open intervals as closed.
- Inserting before validating can overwrite an event with the same start.
- Looking for one closest event without checking both sides can miss an overlap.

## Interview follow-up questions

- **Allow two events at once?** Track double coverage separately and reject only a triple overlap.
- **Support cancellation?** Remove the matching accepted start/end entry from the map.

## Related practice problems

- [My Calendar II](https://leetcode.com/problems/my-calendar-ii/) (Medium) allows double booking.
- [Merge Intervals](https://leetcode.com/problems/merge-intervals/) (Medium) also uses the ordering of interval endpoints.

## Quick revision notes

- Check the nearest accepted interval on each side.
- Touching endpoints are legal.
