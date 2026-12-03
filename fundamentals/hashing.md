# Hashing

A hash map stores a value under a key. For example, `7 -> 1` can mean that the number 7 was seen at index 1. Looking up 7 retrieves the index without scanning every position again. The usual expected cost of a lookup is constant time under standard hashing assumptions.

Choose the key by asking what you want to look up. If you need a count, store `number -> occurrences`. If you need a position, store `number -> index`. In [Two Sum](../02-hashing/0001-two-sum/README.md), lookup precedes insertion so the current index cannot match itself.
