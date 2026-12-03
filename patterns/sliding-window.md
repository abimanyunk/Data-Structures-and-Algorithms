# Sliding window

A window represents a contiguous range from a left index to a right index. For a fixed-size sum, each shift adds the new right value and subtracts the old left value.

```text
[2  4  1]  5    sum = 7
 2 [4  1  5]   sum = 7 - 2 + 5 = 10
```

Variable windows need a trustworthy shrink rule. For example, with only positive values, removing the leftmost element reduces a sum. Negative values can break this reasoning. Before choosing a window, verify why moving either boundary preserves the candidates you still need to consider.
