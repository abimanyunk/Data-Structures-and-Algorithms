"""Import or verify the original LeetCode submissions against their JSON export."""

import argparse
from collections import Counter
import hashlib
import json
from pathlib import Path
import re

from topics import topic_for


ROOT = Path(__file__).resolve().parents[1]
FILENAMES = {"java": "Solution.java", "javascript": "solution.js"}


def load_records(path):
    return json.loads(path.read_bytes())


def json_bytes(value):
    return (json.dumps(value, ensure_ascii=False, indent=2) + "\n").encode("utf-8")


def build_archive(submissions, catalog):
    expected = {}
    entries = []
    slugs = set()
    ids = set()
    catalog_by_slug = {row["titleSlug"]: row for row in catalog}
    for row in sorted(submissions, key=lambda item: int(item["frontendId"])):
        number = row["frontendId"]
        slug = row["titleSlug"]
        if not re.fullmatch(r"[0-9]+", number) or not re.fullmatch(r"[a-z0-9]+(?:-[a-z0-9]+)*", slug):
            raise ValueError(f"Invalid problem identity: {number!r}, {slug!r}")
        if slug in slugs or int(number) in ids:
            raise ValueError(f"Duplicate problem identity: {number} {slug}")
        slugs.add(slug)
        ids.add(int(number))
        if row["submissionStatus"] != "Accepted" or not row["code"].strip():
            raise ValueError(f"Missing accepted source for {slug}")
        catalog_row = catalog_by_slug.get(slug)
        if catalog_row is None or any(
            catalog_row[key] != row[key] for key in ("frontendId", "title", "difficulty")
        ):
            raise ValueError(f"Problem catalog mismatch for {slug}")
        directory = f"{topic_for(row)}/{int(number):04d}-{slug}"
        original = f"{directory}/original/{FILENAMES[row['language']]}"
        metadata = f"{directory}/metadata.json"
        # Encode exactly the decoded export string, preserving all line endings
        # and any leading or trailing whitespace.
        code = row["code"].encode("utf-8")
        expected[original] = code
        expected[metadata] = json_bytes({key: value for key, value in row.items() if key != "code"})
        entries.append({
            "id": number,
            "slug": slug,
            "original": original,
            "metadata": metadata,
            "sha256": hashlib.sha256(code).hexdigest(),
            "metadataSha256": hashlib.sha256(expected[metadata]).hexdigest(),
        })
    catalog_only = [row for row in catalog if row["titleSlug"] not in slugs]
    expected["archive/catalog-only.json"] = json_bytes(catalog_only)
    expected["archive/submissions.json"] = json_bytes(entries)
    return expected


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("submissions", type=Path)
    parser.add_argument("catalog", type=Path)
    parser.add_argument("--import-missing", action="store_true")
    args = parser.parse_args()
    submissions = load_records(args.submissions)
    catalog = load_records(args.catalog)
    expected = build_archive(submissions, catalog)

    # Check all existing originals before writing anything. A discrepancy
    # needs investigation because overwriting could discard an original.
    missing = []
    mismatched = []
    for name, data in expected.items():
        path = ROOT / name
        if not path.is_file():
            missing.append(name)
        elif path.read_bytes() != data:
            mismatched.append(name)
    if mismatched:
        parser.exit(1, "Archive mismatches:\n" + "\n".join(mismatched) + "\n")
    if missing and not args.import_missing:
        parser.exit(1, "Missing files:\n" + "\n".join(missing) + "\n")
    for name in missing:
        path = ROOT / name
        path.parent.mkdir(parents=True, exist_ok=True)
        with path.open("xb") as output:
            output.write(expected[name])
    for name, data in expected.items():
        if (ROOT / name).read_bytes() != data:
            parser.exit(1, f"Archive verification failed: {name}\n")

    counts = Counter(record["language"] for record in submissions)
    print(f"Verified {len(submissions)} originals and metadata records against the export: {dict(counts)}")


if __name__ == "__main__":
    main()
