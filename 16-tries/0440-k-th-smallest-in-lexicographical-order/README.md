# 440. K-th Smallest in Lexicographical Order — Hard

[LeetCode problem](https://leetcode.com/problems/k-th-smallest-in-lexicographical-order/)

## Beginner-friendly problem explanation

Imagine writing every integer from 1 through n as text and sorting those strings. Return the k-th entry, counting from 1. For n=13, the first entries are `1, 10, 11, 12, 13, 2`, so the second answer is 10. With a large n, building the entire ordered list takes too much work.

```text
dictionary tree for n = 13:
1 -> children 10, 11, 12, 13     group size 5
2 -> no children                   group size 1
...
If k = 6, skip all 5 entries under 1 and land on 2.
```

## Prerequisite concepts

- A prefix is the starting digit sequence of an integer's decimal spelling.
- At each depth, values under prefix p occupy a range from p×10^d through (p+1)×10^d−1 before clipping to n.
- Preorder visits a prefix before any of its children.

## Progressive hints

1. Could you walk the full lexicographic order one item at a time?
2. How many items start with 1 for n=13?
3. How can you count a prefix group without enumerating its contents?
4. If a group's size is smaller than your remaining rank, what can you skip?

## Brute-force implementation with detailed comments

The baseline follows the arithmetic lexicographic traversal, going down a digit when possible and otherwise advancing to a sibling. It stops after k entries. A target near n still requires nearly a full traversal. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For n=100 and k=10, first visit 1. The answer is inside its group, so descend to 10. Its group is `[10,100]`; skip both to reach 11. Next skip singletons 11 through 16. The tenth entry is 17.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–9 | For adjacent prefix boundaries a and b, count valid values at each depth using the half-open interval `[a,b)`, clipped at n+1. |
| 12–15 | Begin at prefix 1 and rank 1. Count the size of the current group. |
| 16–18 | If the target is past that group, skip its full size and move to the next sibling. |
| 19–26 | Otherwise count the current prefix once and descend to its first child. Return the prefix at the desired rank. |

## Optimized implementation

Track the remaining zero-based offset within the unvisited order. Count the current prefix group by decimal levels. Skip it if the offset is at least the group size. Otherwise descend after consuming the current prefix itself. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

A linear walk visits k values and its upward moves are amortized across previous downward moves, giving O(k) time and O(1) space. For the optimized method, let D be the number of decimal digits in n. It may examine up to ten sibling groups at each of D levels, and each group count scans O(D) levels. Time is O(D²) and auxiliary space is O(1).

## Explanation of why the algorithm works

All values sharing a prefix form a contiguous interval in dictionary order. The range count measures exactly how many values belong to it, including the prefix itself. If the desired rank lies after that full group, skipping it removes exactly its size from the remaining rank. Otherwise the chosen value is inside the group, so skipping its first entry and going to its first child preserves the target rank.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `13`, `2` | `10` | The first child precedes root 2 |
| `1`, `1` | `1` | Smallest possible full input |
| `13`, `6` | `2` | Skip the whole 1-prefixed group |
| `100`, `10` | `17` | Visit a deeper prefix and resume at its sibling |
| `1000`, `1000` | `999` | Final item lies in the last root group |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). The harness also checks the last rank at n=1,000,000,000 for both prefix-counting variants, while the linear baseline runs the small fixtures.

## Common beginner mistakes

- Mixing a zero-based remaining offset with one-based rank creates an off-by-one skip.
- Forgetting that the prefix itself counts loses its first item.
- Using int for repeatedly multiplied range endpoints can overflow near the maximum n.

## Interview follow-up questions

- **Why clip at n+1?** We count half-open intervals, so n must still be included.
- **Can this be adapted to another base?** Multiply bounds by the base and enumerate that base's digits.

## Related practice problems

- [Lexicographical Numbers](https://leetcode.com/problems/lexicographical-numbers/) (Medium) performs the full walk.
- [Implement Trie](https://leetcode.com/problems/implement-trie-prefix-tree/) (Medium) makes prefix subtrees explicit.

## Quick revision notes

- Count every power-of-ten range of a prefix.
- Skip groups when possible, otherwise descend.
