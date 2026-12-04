# 641. Design Circular Deque — Medium

[LeetCode problem](https://leetcode.com/problems/design-circular-deque/) · Ring buffer · Deque

## Beginner-friendly problem explanation

Build a fixed-capacity container that permits adding or removing values at either end. A deque is a double-ended queue. Insertion fails when it is full and deletion fails when it is empty. Reading an empty end returns −1. Think of the storage slots as a circle so a position just after the last slot comes back to slot zero.

```text
physical slots:  [ c ][ _ ][ a ][ b ]
index:             0    1    2    3
logical order:              a -> b -> c
front = 2, size = 3, next free slot = (2+3) % 4 = 1
```

## Prerequisite concepts

- A fixed array has physical indexes. The deque's logical order may start at any index.
- Modulo by capacity wraps a nonnegative offset back into the array.
- A size counter distinguishes full and empty even if two positions happen to meet.

## Progressive hints

1. How could a normal list implement adding or removing at either end?
2. How can an array avoid shifting every item when you insert at the front?
3. If you know the front and size, which physical slot comes after the last value?
4. Do you need to erase a deleted slot if queries only read active positions?

## Brute-force implementation with detailed comments

The [list baseline](brute-force/MyCircularDeque.java) uses an ordinary ArrayList, enforcing a maximum length. The first and last positions give the query results, but operations at the front can shift every remaining item.

## Step-by-step dry run

| Operation | Front index | Size | Logical order at capacity 3 |
|---|---:|---:|---|
| Start | 0 | 0 | Empty |
| Insert last 1 | 0 | 1 | 1 |
| Insert last 2 | 0 | 2 | 1, 2 |
| Insert front 3 | 2 | 3 | 3, 1, 2 |
| Delete last | 2 | 2 | 3, 1 |
| Insert front 4 | 1 | 3 | 4, 3, 1 |

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json). The local runner supplies the [Arrays import](tests/java-imports.txt) in a temporary copy.

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–12 | Allocate storage, fill with −1, and start both pointers and the count at zero. |
| 14–32 | Reject overflow. Otherwise move front one slot backward with wraparound, store the new value, and increment size. |
| 34–53 | Reject overflow. Write to the next back slot, advance back with wraparound, and increment size. |
| 55–74 | Reject underflow. Clear and advance front, then decrease the count. |
| 76–90 | Reject underflow, move back to the last occupied position, clear it, and decrease the count. |
| 92–108 | Read front or the slot before back, returning −1 when empty. |
| 110–117 | Test for empty or full using size. |

## Optimized implementation

The [ring-buffer version](optimized/MyCircularDeque.java) stores only front and size. Logical position i maps to `(front+i)%capacity`. Rear insertion writes at logical position size, and rear removal decreases size. Neither operation needs a separate back pointer.

## Time and space complexity derivation

Let k be capacity. Front changes in the baseline can shift up to k items, taking O(k) time. Its back insertion is amortized O(1) and reads are O(1). Both ring implementations perform a bounded number of slot or pointer changes per operation, all in O(1) time. Each implementation uses O(k) slots at capacity.

## Explanation of why the algorithm works

The live deque occupies exactly the `size` slots starting at front around the circle. Moving front backward opens a new first slot. Writing at offset size opens a new last slot. Advancing front removes the old first slot, and decreasing size removes the old last one. Capacity and emptiness checks keep those actions within the live range, so the logical order always matches the deque.

## Edge cases and test cases

- At capacity one, front and rear refer to the same live slot.
- A full deque rejects insertion without changing its ends.
- Deleting from an empty deque fails, and both getters return −1.
- Wrapping from one end of the underlying array to the other preserves logical order.

The [test sequences](tests/cases.json) and [Java harness](tests/Test.java) also compare 8,000 generated operations with a standard deque, checking both ends after each operation.

## Common beginner mistakes

- Applying Java's remainder to a negative index without adding capacity first.
- Using an internal sentinel value to infer size instead of maintaining the actual count.
- Treating the slot for the next rear insertion as the last active element.

## Interview follow-up questions

- **Can you grow the capacity?** Copy entries in logical order into a bigger array and reset front to zero.
- **Could you use a linked list?** Yes. A doubly linked list supports both ends in O(1) but allocates one node per value.

## Related practice problems

- [Design Circular Queue](https://leetcode.com/problems/design-circular-queue/) (Medium) has one insertion end and one deletion end.
- [Design Front Middle Back Queue](https://leetcode.com/problems/design-front-middle-back-queue/) (Medium) extends the operation set.

## Quick revision notes

- Use size to distinguish full and empty.
- Logical offset i wraps to `(front+i)%capacity`.
- Check capacity before insertions and size before deletions.
