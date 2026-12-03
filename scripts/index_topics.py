"""Regenerate the numbered topic indexes from the manifest and guide files."""

import argparse
import json

from check_java_guides import ROOT
from topics import TOPICS


def render_indexes():
    entries = json.loads((ROOT / "archive/submissions.json").read_bytes())
    rows = {topic: [] for topic in TOPICS}
    for entry in entries:
        metadata = ROOT / entry["metadata"]
        topic = metadata.parent.parent.name
        record = json.loads(metadata.read_bytes())
        title = record["title"].replace("|", "\\|").replace("[", "\\[").replace("]", "\\]")
        has_guide = (metadata.parent / "README.md").is_file()
        target = "README.md" if has_guide else "metadata.json"
        state = "Guide available" if has_guide else "Archived original"
        rows[topic].append(
            f"| {entry['id']} | [{title}]({metadata.parent.name}/{target}) | "
            f"{record['difficulty'].title()} | {state} |"
        )
    for topic, label in TOPICS.items():
        lines = [
            f"# {label}", "",
            "See the [roadmap](../ROADMAP.md) and the [progress tracker](../PROGRESS.md).", "",
            "| LeetCode | Problem | Difficulty | Status |",
            "|---:|---|---|---|", *rows[topic], "",
        ]
        yield ROOT / topic / "README.md", "\n".join(lines)


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--check", action="store_true")
    args = parser.parse_args()
    stale = []
    for path, content in render_indexes():
        if args.check:
            if not path.is_file() or path.read_text(encoding="utf-8") != content:
                stale.append(str(path.relative_to(ROOT)))
        else:
            path.write_text(content, encoding="utf-8")
    if stale:
        raise SystemExit("Regenerate the topic indexes: " + ", ".join(stale))
