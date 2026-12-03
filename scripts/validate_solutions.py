"""Verify the tracked archive and run tests for each published guide."""

import argparse
import hashlib
import json
from pathlib import Path
import subprocess
import tempfile

from check_java_guides import ROOT, VARIANTS, check, sections
from topics import TOPICS, topic_for


def digest(path):
    return hashlib.sha256(path.read_bytes()).hexdigest()


def check_js(problem):
    tests = problem / "tests"
    for variant in VARIANTS:
        if variant == "brute-force" and (problem / variant / "not-applicable.md").is_file():
            if (problem / variant / "solution.js").exists():
                raise ValueError("Found both brute-force code and a not-applicable note")
            continue
        with tempfile.TemporaryDirectory(prefix="dsa-js-") as directory:
            source = problem / variant / "solution.js"
            # The harness reads this absolute path and loads the original as
            # judge-style script code using node:vm, with any required stubs.
            subprocess.run(["node", "--check", source], check=True, timeout=30)
            subprocess.run(
                ["node", tests / "test.cjs", source], cwd=directory, check=True, timeout=30,
            )


def validate(archive_only):
    expected = sections(ROOT / "templates/problem.md")
    entries = json.loads((ROOT / "archive/submissions.json").read_bytes())
    originals = set()
    metadata_files = set()
    guide_count = 0
    failures = []
    for entry in entries:
        try:
            original = ROOT / entry["original"]
            metadata = ROOT / entry["metadata"]
            record = json.loads(metadata.read_bytes())
            problem = metadata.parent
            if original in originals or metadata in metadata_files:
                raise ValueError("Duplicate archive paths")
            originals.add(original)
            metadata_files.add(metadata)
            folder = ROOT / topic_for(record) / f"{int(record['frontendId']):04d}-{record['titleSlug']}"
            if problem != folder or original.parent != folder / "original":
                raise ValueError("Unexpected topic or problem folder")
            if (entry["id"], entry["slug"], record["submissionStatus"]) != (
                record["frontendId"], record["titleSlug"], "Accepted"
            ):
                raise ValueError("Manifest identity or acceptance status differs from metadata")
            if digest(original) != entry["sha256"] or digest(metadata) != entry["metadataSha256"]:
                raise ValueError("Original or metadata checksum mismatch")
            guide = problem / "README.md"
            if not guide.exists():
                continue
            guide_count += 1
            if sections(guide) != expected:
                raise ValueError("README headings differ from the required template")
            if not (problem / "tests/cases.json").is_file():
                raise ValueError("Missing tests/cases.json")
            json.loads((problem / "tests/cases.json").read_bytes())
            if archive_only:
                continue
            if record["language"] == "java":
                check(problem, expected)
            elif record["language"] == "javascript":
                check_js(problem)
            else:
                raise ValueError(f"Unsupported language {record['language']}")
        except (KeyError, OSError, ValueError, subprocess.SubprocessError) as error:
            failures.append(f"{entry['slug']}: {error}")
    disk_originals = {p for topic in TOPICS for p in (ROOT / topic).glob("*/original/*") if p.is_file()}
    disk_metadata = {p for topic in TOPICS for p in (ROOT / topic).glob("*/metadata.json")}
    if disk_originals != originals or disk_metadata != metadata_files:
        failures.append("Original and metadata files on disk differ from the manifest")
    if failures:
        raise SystemExit("\n".join(failures))
    print(f"Verified {len(entries)} archived submissions and {guide_count} guide structures.")


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--archive-only", action="store_true", help="Skip running implementations")
    validate(parser.parse_args().archive_only)
