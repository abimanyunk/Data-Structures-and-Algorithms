# Pattern recognition

Start with an example and write the simplest correct search. Mark the work that repeats. The repeated operation gives you a clue about which information to retain.

| Repeated work | Approach to investigate |
|---|---|
| Searching for a value already seen | Hash map or set |
| Summing overlapping contiguous ranges | Prefix sum or window |
| Testing all pairs in sorted order | Two pointers with a monotonic rule |
| Solving the same smaller state repeatedly | Memoization or tabulation |
| Selecting the next smallest or largest candidate | Heap |

For each candidate, write one sentence describing what must remain true after every iteration. Check this sentence on a smallest input and an example with duplicates.
