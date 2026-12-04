# Learning Progress

The target is 478 tutorials, one for each accepted submission in the supplied export.

| Stage | Easy | Medium | Hard | Total |
|---|---:|---:|---:|---:|
| Original bytes and submission metadata verified against export | 129 | 279 | 70 | 478 |
| Finished guides with local tests | 5 | 6 | 1 | 12 |
| Tutorials pending | 124 | 273 | 69 | 466 |

## Problem log

| Date | Problem / link | Difficulty | Pattern | Status | Next revision |
|---|---|---|---|---|---|
| See submission metadata | [1. Two Sum](02-hashing/0001-two-sum/README.md) | Easy | Hashing | 15 sections, 6 tests per implementation | — |
| See submission metadata | [2. Add Two Numbers](07-linked-list/0002-add-two-numbers/README.md) | Medium | Linked list | 15 sections, 10,008 tests per implementation | — |
| See submission metadata | [9. Palindrome Number](01-arrays/0009-palindrome-number/README.md) | Easy | Decimal digits | 15 sections, 65,010 tests per implementation | — |
| See submission metadata | [11. Container With Most Water](03-two-pointers/0011-container-with-most-water/README.md) | Medium | Two pointers | 15 sections, 5,462 tests per implementation | — |
| See submission metadata | [15. 3Sum](03-two-pointers/0015-3sum/README.md) | Medium | Two pointers | 15 sections, 19,506 tests per implementation | — |
| See submission metadata | [19. Remove Nth Node From End of List](07-linked-list/0019-remove-nth-node-from-end-of-list/README.md) | Medium | Linked list | 15 sections, 470 tests per implementation | — |
| See submission metadata | [21. Merge Two Sorted Lists](07-linked-list/0021-merge-two-sorted-lists/README.md) | Easy | Linked list | 15 sections, 1,230 tests per implementation, with node-reuse checks for the educational variants | — |
| See submission metadata | [23. Merge k Sorted Lists](07-linked-list/0023-merge-k-sorted-lists/README.md) | Hard | Heap and linked lists | 15 sections, 1,005 tests per implementation | — |
| See submission metadata | [26. Remove Duplicates from Sorted Array](03-two-pointers/0026-remove-duplicates-from-sorted-array/README.md) | Easy | Two pointers | 15 sections, 466 tests per implementation | — |
| See submission metadata | [27. Remove Element](03-two-pointers/0027-remove-element/README.md) | Easy | Two pointers | 15 sections, 4,377 tests per implementation | — |
| See submission metadata | [38. Count and Say](01-arrays/0038-count-and-say/README.md) | Medium | Consecutive runs | 15 sections, 37 tests per implementation | — |
| See submission metadata | [40. Combination Sum II](10-backtracking/0040-combination-sum-ii/README.md) | Medium | Backtracking | 15 sections, 1,006 tests per implementation | — |

## Validation

All listed guides passed the section-order check and their implementations passed independent local Java runs. The ASCII diagrams were checked against the guide examples. The pending entries have archived originals and metadata. They still need tutorial authoring and behavioral testing. The educational implementations have local test results only.

```sh
python3 scripts/validate_solutions.py
```

The archive contains 474 Java and 4 JavaScript submissions marked Accepted in the source export. [Eight additional catalog entries](archive/catalog-only.json) lacked submission records in that export and fall outside the 478-guide target.

Verify original file bytes and metadata with:

```sh
python3 scripts/archive_submissions.py /path/to/leetcode-solutions.json /path/to/leetcode-problems.json
```

The [checksum manifest](archive/submissions.json) records paths and SHA-256 checksums for both originals and their metadata. The topic layout uses exported tags and a priority order to select one folder when several patterns apply. The original tags remain in each metadata file.

## Weekly review

Record actual problems, lessons, mistakes and next steps using the [weekly template](templates/weekly-review.md). Count each unique problem once; exclude unfinished attempts from solved totals.
