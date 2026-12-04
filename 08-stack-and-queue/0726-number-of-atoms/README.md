# 726. Number of Atoms — Hard

[LeetCode problem](https://leetcode.com/problems/number-of-atoms/)

## Beginner-friendly problem explanation

Read a formula as a string and return the number of times each atom symbol occurs, with symbols sorted alphabetically. A number after an atom multiplies that atom. A number after a parenthesized group multiplies the whole group. Omit a trailing count when it equals one.

```text
Mg(OH)2 = Mg + 2 × (O + H)
counts: H=2, Mg=1, O=2
output: H2MgO2
```

## Prerequisite concepts

- An atom symbol begins with an uppercase letter and can have lowercase letters after it.
- An omitted count means 1. A count may contain several digits.
- A stack holds multipliers or separate atom counts for groups that are currently nested.

## Progressive hints

1. How can you separate an atom's lowercase letters from the next atom's uppercase letter?
2. When do you learn a group's multiplier while reading left to right?
3. Would scanning from right to left reveal a group's multiplier before you visit its contents?

## Brute-force implementation with detailed comments

Parse into recursive groups. Keep a map of counts in each group and merge it into the parent after reading the multiplier. This mirrors the grammar and makes the scope of a multiplier explicit. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

Read `Mg(OH)2` from the end. The `)2` begins a group with active multiplier 2. Visit H and O in reverse order, adding 2 of each. Crossing `(` restores multiplier 1, so Mg contributes one. Sort the three symbols.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–6 | Prepare a result map, a stack of group maps, and a character index. |
| 8–15 | Start a fresh group map at an opening parenthesis. |
| 17–33 | At a closing parenthesis, read its multiplier, pop the group, multiply the counts, and merge into the map one level out. |
| 36–55 | Read a stretch of atoms and counts outside parentheses. A new uppercase letter commits the previous symbol and starts another. |
| 57–68 | Convert counts to strings, omit counts of one, sort the resulting entries, join, and return. |
| 69–70 | Close the method and class. |

## Optimized implementation

Scan backward with an active group multiplier. At a right parenthesis, save the old multiplier and multiply it by the trailing count. At a left parenthesis, restore the saved value. Each atom then contributes directly to one global map. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

Let n be formula length, d nesting depth, and u the number of distinct atom names. Repeated group-map merges can do up to O(nd) entry work, or O(n²) when d grows with n, beyond parsing and the final sort. The reverse scan takes expected O(n) parsing/counting work with bounded hash lookup, then O(u log(u+1)) name comparisons to sort; comparison cost depends on symbol length. It uses O(u+d) map entries and stack values apart from strings.

## Explanation of why the algorithm works

At each atom, the active multiplier is the product of exactly the groups enclosing it: reverse traversal adds a multiplier on crossing its right edge and restores the earlier product on crossing the left edge. Multiplying that product by the atom's own count gives its precise contribution. Summing repeated symbols and emitting sorted names then gives the requested result.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `"H2O"` | `"H2O"` | One atom has an omitted count |
| `"Mg(OH)2"` | `"H2MgO2"` | A group multiplier applies to two elements |
| `"K4(ON(SO3)2)2"` | `"K4N2O14S4"` | Nested multipliers |
| `"Be32"` | `"Be32"` | Multi-letter symbol and multi-digit count |
| `"(H2)10H"` | `"H21"` | Combine counts from separate places |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Assuming all symbols are one uppercase character splits names like Mg.
- Multiplying only the last atom after a closing parenthesis ignores the rest of the group.
- Scanning digits backward without reversing their place values turns 12 into 21.

## Interview follow-up questions

- **Return a structured result?** Keep the final map and omit formatting.
- **Validate malformed formulas?** Check matching parentheses, required uppercase starts, and legal positive counts as you parse.

## Related practice problems

- [Decode String](https://leetcode.com/problems/decode-string/) (Medium) also applies multipliers to nested groups.
- [Basic Calculator](https://leetcode.com/problems/basic-calculator/) (Hard) parses a different nested grammar.

## Quick revision notes

- Count groups with a stack.
- Backward scanning applies active multipliers once per atom.
