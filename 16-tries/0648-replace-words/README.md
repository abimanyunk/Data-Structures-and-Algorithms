# 648. Replace Words — Medium

[LeetCode problem](https://leetcode.com/problems/replace-words/)

## Beginner-friendly problem explanation

Replace each word in a sentence with its shortest root from the dictionary, if one exists. A root must be a prefix, which means it starts at the first character of the word. For `cattle`, a dictionary containing `cat` and `catt` replaces it with `cat`.

```text
dictionary: cat, catt
cattle: c -> a -> t* -> t* -> l -> e
                  stop at the first root marker: cat
```

## Prerequisite concepts

- A prefix starts at the beginning of a word.
- A trie stores shared prefixes along paths of characters.
- A terminal flag marks where a complete dictionary root ends.

## Progressive hints

1. How would you choose among several dictionary prefixes for a word?
2. Can different roots reuse the same initial characters in a trie?
3. When traversing a word, why is the first terminal the shortest match?

## Brute-force implementation with detailed comments

For every sentence word, compare it with every root using `startsWith`. Keep the shortest match and join the replaced words with single spaces. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For dictionary `[a,aa,aaa]` and word `aaaa`, the first trie step reads a and reaches a terminal immediately. Return `a`; there is no need to inspect the later terminals at `aa` or `aaa`. A word beginning with b leaves the trie at the first step and is kept.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–7 | Create a fresh trie and insert every dictionary word. |
| 8–15 | Split the sentence, append each searched word, and trim the trailing separator. |
| 16–31 | Read characters in order. Return the original word when a path is missing, or return the prefix at the first terminal. |
| 34–45 | Follow or create child nodes for a root, then mark its final node as terminal. |
| 46–53 | Each trie node has 26 lowercase child slots and a terminal flag. |

## Optimized implementation

Build a trie for the dictionary. For each input word, read characters until a path is missing or a root ends. Use a joiner to handle separators. The accepted original uses the same prefix-tree strategy. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

If there are R roots, W sentence words, and at most m characters compared per root check, the baseline takes O(W R m) time plus text parsing and output. Trie methods build in O(D) time for D total dictionary characters and scan at most the total sentence length S, taking O(D+S) time. Trie storage is O(D) for a fixed alphabet, plus the split words and constructed output.

## Explanation of why the algorithm works

Every trie path labels exactly its prefix, and a terminal marks a whole dictionary root. A missing edge proves that no longer dictionary root can follow the word's prefix. Since each additional character increases the length by one, the first terminal encountered is the shortest matching root.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `["cat","bat","rat"]`, `"the cattle was rattled by the battery"` | `"the cat was rat by the bat"` | Replace several roots, leave unrelated words intact |
| `["a","aa","aaa"]`, `"aaaa bb aa"` | `"a bb a"` | Always use the shortest root |
| `["abc"]`, `"ab abc zabc"` | `"ab abc zabc"` | A root must start at index zero and fit inside the word |
| `["an","another","ant"]`, `"another anthem ant"` | `"an an an"` | Short root can replace a longer exact dictionary word |
| `["x"]`, `"word"` | `"word"` | No match |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Accepting a matching substring later in a word violates the prefix rule.
- Continuing after a terminal can produce a longer root than required.
- Replacing a word with a nonterminal trie prefix is invalid.

## Interview follow-up questions

- **What if the alphabet is large?** Store a map of actual children instead of all alphabet slots.
- **What if dictionary roots are updated often?** Share a trie across queries and maintain terminal counts or delete unused branches.

## Related practice problems

- [Implement Trie](https://leetcode.com/problems/implement-trie-prefix-tree/) (Medium) practices the underlying data structure.
- [Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) (Easy) practices prefix comparison.

## Quick revision notes

- Only prefix matches qualify.
- Return immediately at the first terminal.
