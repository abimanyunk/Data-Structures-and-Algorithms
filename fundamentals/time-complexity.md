# Time complexity

Choose what the input size means before counting. For an array of length `n`, one pass checks at most `n` elements. Doubling the input roughly doubles the work, so a full scan is linear, written `O(n)`.

Trying each distinct pair checks `(n-1) + (n-2) + … + 1 = n(n-1)/2` pairs. Doubling the input roughly quadruples the work, so the upper bound is quadratic, written `O(n²)`. An early return may help a particular input; the worst-case bound still counts an answer found at the end.

In [Two Sum](../02-hashing/0001-two-sum/README.md), identify what operation the nested loops repeat and what the map remembers so that the second scan can be skipped.
