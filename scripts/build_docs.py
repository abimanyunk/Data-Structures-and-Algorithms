"""Build the GitHub Pages site from the repository's learning material."""

import json
from pathlib import Path
import shutil
import subprocess
import sys
import tempfile

from check_java_guides import ROOT
from topics import TOPICS


def main():
    with tempfile.TemporaryDirectory(prefix="dsa-docs-") as directory:
        staging = Path(directory)
        docs = staging / "docs"
        docs.mkdir()
        for filename in ("README.md", "PROGRESS.md", "ROADMAP.md", "CONTRIBUTING.md"):
            destination = "index.md" if filename == "README.md" else filename
            shutil.copy2(ROOT / filename, docs / destination)
        for folder in (*TOPICS, "archive", "fundamentals", "patterns", "study-plans",
                       "interview-preparation", "revision", "notes", "templates"):
            shutil.copytree(ROOT / folder, docs / folder, ignore=shutil.ignore_patterns(".DS_Store"))
        config = staging / "mkdocs.yml"
        # JSON is a subset of YAML. Absolute output keeps the site outside the
        # temporary directory so the Pages workflow can upload it.
        config.write_text(json.dumps({
            "site_name": "Data Structures & Algorithms",
            "site_url": "https://abimanyunk.github.io/Data-Structures-and-Algorithms/",
            "repo_url": "https://github.com/abimanyunk/Data-Structures-and-Algorithms",
            "edit_uri": "",
            "site_dir": str(ROOT / "site"),
            "exclude_docs": "!/templates/",
            "validation": {"links": {"not_found": "warn"}},
        }), encoding="utf-8")
        subprocess.run(
            [sys.executable, "-m", "mkdocs", "build", "--strict", "-f", config],
            cwd=ROOT, check=True,
        )


if __name__ == "__main__":
    main()
