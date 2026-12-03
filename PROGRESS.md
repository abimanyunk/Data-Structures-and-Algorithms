# Learning Progress

The target is 478 tutorials, one for each accepted submission in the supplied export.

| Stage | Easy | Medium | Hard | Total |
|---|---:|---:|---:|---:|
| Original bytes and submission metadata verified against export | 129 | 279 | 70 | 478 |
| Finished guides with local tests | 0 | 0 | 0 | 0 |

## Problem log

| Date | Problem / link | Difficulty | Pattern | Status | Next revision |
|---|---|---|---|---|---|

The archive contains 474 Java and 4 JavaScript submissions marked Accepted in the source export. [Eight additional catalog entries](archive/catalog-only.json) lacked submission records in that export and fall outside the 478-guide target.

Verify original file bytes and metadata with:

```sh
python3 scripts/archive_submissions.py /path/to/leetcode-solutions.json /path/to/leetcode-problems.json
```

The [checksum manifest](archive/submissions.json) records the original file path and SHA-256 for each problem. This check verifies preservation. Compilation, behavioral testing, and guide review are tracked separately.

Status: Attempted, Solved with hints, Solved independently, Needs revision, Mastered (independent re-solve).

## Weekly review

Record actual problems, lessons, mistakes and next steps using the [weekly template](templates/weekly-review.md). Count each unique problem once; exclude unfinished attempts from solved totals.
