# Two pointers

Two pointers track two positions. Start at opposite ends of a sorted array when the sum tells you which end can safely move. For `[1, 4, 6, 10]` and target 10, `1 + 10` is too large. Pairing 10 with any later left position only raises the sum, so discard the right position. Then `1 + 6` is too small, so move the left pointer and find `4 + 6`.

The argument relies on sorted values. If original indexes matter and the input is unsorted, preserve the indexes while sorting or use a map as in [Two Sum](../02-hashing/0001-two-sum/README.md).
