"""Check guide structure and run Java tests with one implementation per build."""

import argparse
from pathlib import Path
import re
import subprocess
import tempfile


ROOT = Path(__file__).resolve().parents[1]
VARIANTS = ("original", "brute-force", "optimized")


def sections(path):
    headings = []
    fence = None
    for line in path.read_text(encoding="utf-8").splitlines():
        marker = re.match(r"^(`{3,}|~{3,})(.*)$", line)
        if marker:
            chars, info = marker.groups()
            if fence is None:
                fence = chars
            elif chars[0] == fence[0] and len(chars) >= len(fence) and not info.strip():
                fence = None
        elif fence is None and line.startswith("## "):
            headings.append(line[3:])
    if fence is not None:
        raise ValueError(f"Unclosed code or diagram fence: {path}")
    return headings


def check(problem, expected):
    if sections(problem / "README.md") != expected:
        raise ValueError("README headings differ from the required template")
    support = sorted((problem / "tests").glob("*.java"))
    if problem / "tests" / "Test.java" not in support:
        raise ValueError("Missing tests/Test.java")
    for variant in VARIANTS:
        sources = sorted((problem / variant).glob("*.java"))
        if variant == "brute-force" and (problem / variant / "not-applicable.md").is_file():
            if sources:
                raise ValueError("Found both brute-force code and a not-applicable note")
            print(f"{problem.name}/{variant}: see not-applicable.md", flush=True)
            continue
        print(f"{problem.name}/{variant}:", flush=True)
        if len(sources) != 1:
            raise ValueError(f"Expected one Java implementation in {variant}, got {len(sources)}")
        source = sources[0]
        with tempfile.TemporaryDirectory(prefix="dsa-java-") as directory:
            imports = problem / "tests/java-imports.txt"
            if variant == "original" and imports.is_file():
                # LeetCode supplies common imports. Recreate that context in a
                # temporary compilation unit, leaving the archived bytes alone.
                wrapped = Path(directory) / source.name
                wrapped.write_bytes(imports.read_bytes() + b"\n" + source.read_bytes())
                source = wrapped
            subprocess.run(
                ["javac", "-encoding", "UTF-8", "-d", directory, source, *support],
                cwd=problem, check=True, timeout=30,
            )
            subprocess.run(
                ["java", "-cp", directory, "Test", variant], cwd=problem, check=True, timeout=30,
            )


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("problems", nargs="+", type=Path)
    args = parser.parse_args()
    expected = sections(ROOT / "templates/problem.md")
    failures = []
    for selected in args.problems:
        problem = selected.resolve()
        try:
            check(problem, expected)
        except (OSError, ValueError, subprocess.SubprocessError) as error:
            failures.append(f"{problem.name}: {error}")
    if failures:
        parser.exit(1, "\n".join(failures) + "\n")


if __name__ == "__main__":
    main()
