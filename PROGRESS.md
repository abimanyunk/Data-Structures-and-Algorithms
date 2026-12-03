# Learning Progress

The target is 478 tutorials, one for each accepted submission in the supplied export.

| Stage | Easy | Medium | Hard | Total |
|---|---:|---:|---:|---:|
| Original bytes and submission metadata verified against export | 129 | 279 | 70 | 478 |
| Finished guides with local tests | 1 | 1 | 0 | 2 |
| Tutorials pending | 128 | 278 | 70 | 476 |

## Problem log

| Date | Problem / link | Difficulty | Pattern | Status | Next revision |
|---|---|---|---|---|---|
| See submission metadata | [1. Two Sum](problems/0001-two-sum/README.md) | Easy | Hashing | 15 sections, 6 tests per implementation | — |
| See submission metadata | [2. Add Two Numbers](problems/0002-add-two-numbers/README.md) | Medium | Linked list | 15 sections, 10,008 tests per implementation | — |

## Validation

Both guides passed the section-order check and all three implementations passed independent local Java runs. The ASCII diagrams were checked against the guide examples. The pending entries have archived originals and metadata. They still need tutorial authoring and behavioral testing. The educational implementations have local test results only.

```sh
python3 scripts/check_java_guides.py problems/0001-two-sum problems/0002-add-two-numbers
```

The archive contains 474 Java and 4 JavaScript submissions marked Accepted in the source export. [Eight additional catalog entries](archive/catalog-only.json) lacked submission records in that export and fall outside the 478-guide target.

Verify original file bytes and metadata with:

```sh
python3 scripts/archive_submissions.py /path/to/leetcode-solutions.json /path/to/leetcode-problems.json
```

The [checksum manifest](archive/submissions.json) records the original file path and SHA-256 for each problem. This check verifies preservation. Compilation, behavioral testing, and guide review are tracked separately.

## Weekly review

Record actual problems, lessons, mistakes and next steps using the [weekly template](templates/weekly-review.md). Count each unique problem once; exclude unfinished attempts from solved totals.
