# 432. All O`one Data Structure — Hard

[LeetCode problem](https://leetcode.com/problems/all-oone-data-structure/) · Hash map · Doubly linked list

## Beginner-friendly problem explanation

Build a counter for named keys. Incrementing a new key gives it count 1. Decrementing a key removes it if its count reaches zero. At any time, return a key with the smallest or largest positive count. If several keys tie, any of them is valid. Return an empty string when there are no keys. The challenge is to support all four operations in constant average time.

```text
                         counts increase →
head <-> [1: banana] <-> [2: apple, pear] <-> tail
             ^                    ^
         getMinKey            getMaxKey
```

## Prerequisite concepts

- A hash map tells you where a named key is stored without scanning the other keys.
- A doubly linked list lets you attach or remove a known node by updating its two neighboring links.
- A bucket groups all keys with the same count. Empty sentinel nodes mark the two ends and simplify the link operations.
- A linked hash set stores unique keys. It also lets you retrieve one member without scanning over empty table slots.

## Progressive hints

1. How would you implement increments and decrements with just a map?
2. What makes finding the minimum or maximum slow if the map is the only structure?
3. If a key's count changes from 4 to 5, where can the count-5 bucket appear relative to the count-4 bucket?
4. Where do the smallest and largest counts live when every bucket is nonempty and buckets stay sorted?

## Brute-force implementation with detailed comments

Use a [map of counts](brute-force/AllOne.java). It makes updates straightforward, but each extrema query walks through all live keys. This baseline is useful as an independent reference for test sequences.

## Step-by-step dry run

| Operation | Nonempty buckets | Resulting extrema |
|---|---|---|
| Increment apple | 1: apple | Both apple |
| Increment banana | 1: apple, banana | Either key for either query |
| Increment apple | 1: banana → 2: apple | Min banana, max apple |
| Decrement apple | 1: banana, apple | Both tied; bucket 2 disappears |
| Decrement banana | 1: apple | Both apple |
| Decrement apple | None | Both empty strings |

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json). The harness provides [Java imports](tests/java-imports.txt) and a local [Pair type](tests/Pair.java) without editing the archived file. The original uses an ordered set, so its updates do not meet the prompt's constant-average-time target.

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Declare the solution class, a count map, and a tree of count/key pairs. |
| 5–8 | Create both collections. Order pairs by count, using the key as a tiebreaker so equal counts keep distinct keys. |
| 10–15 | Read the old count, save the incremented count, remove the old pair, and insert the new pair. Removing a missing count-zero pair is harmless. |
| 17–24 | Remove the old pair. Delete the map entry at count 1, or save a new pair with count one less. |
| 27–34 | Return one key from the last or first pair, with an empty string when the set has no entries. |
| 36–43 | Show how the judge calls the four operations. |

## Optimized implementation

With [linked count buckets](optimized/AllOne.java), map a key directly to its current bucket. On increment, inspect the next bucket. On decrement, inspect the previous one. If the desired count is missing, insert a bucket in that gap. Remove a source bucket after its last key leaves. Return any key from the first or last live bucket.

## Time and space complexity derivation

With u live keys, the baseline uses expected O(1) map updates and O(u) scans for the minimum and maximum. The original uses O(log(u+1)) ordered-set updates and endpoint lookups bounded by the tree height. The optimized version changes only a known bucket and a neighbor, taking expected O(1) per operation with bounded-length keys and expected constant-time hashing. It stores one map entry and one bucket membership per key, and at most u live buckets. This is O(u) logical storage, with collection capacities subject to implementation allocation behavior.

## Explanation of why the algorithm works

Every key sits in its one matching count bucket, and buckets appear in strictly increasing count order. Changing a count by one means the destination is an immediate neighbor or a new bucket between neighboring counts. Moving the key there and deleting empty buckets preserves both rules. The smallest and largest nonempty counts are consequently the first and last live buckets, whose members are exactly the allowable answers.

## Edge cases and test cases

- With no live keys, both queries return the empty string.
- Several keys can share a bucket. Returning any key at the requested extreme is valid.
- Decrementing a count-one key removes it. Incrementing it again starts at 1.
- Decrementing from count 3 to a missing count 2 must insert the bucket in the correct gap.

The [test sequences](tests/cases.json) and [Java harness](tests/Test.java) also check both extrema after 5,000 reproducible operations against a plain count map. The harness accepts all valid keys in a tie.

## Common beginner mistakes

- Leaving an empty bucket at the front or back makes the extrema query fail.
- Removing the old bucket before saving its neighboring position can make insertion use disconnected links.
- Mapping a key to its prior bucket after moving it breaks the next update.
- Keeping separate buckets for the same count makes local movement ambiguous.

## Interview follow-up questions

- **What if a count can change by an arbitrary amount?** The destination may no longer be adjacent. An ordered index over counts could recover it with logarithmic work.
- **Why two sentinels?** Insertion and deletion use the same link changes at the ends as in the middle.
- **What if tie order is specified?** The bucket's collection must support that order. Requiring lexical order can make key moves more expensive.

## Related practice problems

- [LRU Cache](https://leetcode.com/problems/lru-cache/) (Medium) combines a map with a doubly linked list.
- [LFU Cache](https://leetcode.com/problems/lfu-cache/) (Hard) manages keys grouped by access frequency.

## Quick revision notes

- Map each key to its count bucket.
- Move only one bucket step per update and remove empty buckets.
- The first and last live buckets give the minimum and maximum.
