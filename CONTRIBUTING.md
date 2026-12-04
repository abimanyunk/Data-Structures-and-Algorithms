# Contributing

Find the problem's numbered topic in the [roadmap](ROADMAP.md). Keep the original submission and its metadata intact. Use the [15-section template](templates/problem.md), write for someone new to the pattern, and put a diagram inside the section where it helps explain the example.

Keep the implementations in `original/`, `brute-force/`, and `optimized/`. For Java, keep one implementation source file per variant. Design problems can name the educational file after the class the judge calls, such as `AllOne.java`. If a separate brute force adds no meaningful approach, explain why in the guide and in `brute-force/not-applicable.md`. If the original and optimized versions have the same asymptotic complexity, explain what the educational implementation clarifies.

Store test inputs and expected outputs in `tests/cases.json`. Java guides also provide `tests/Test.java` and any judge-style types in the test directory. The Java harness receives the variant name as its first argument. When an original relies on judge-supplied imports, put those imports in `tests/java-imports.txt` so the runner can prepend them to a temporary compilation copy. JavaScript guides provide `tests/test.cjs`. It receives the implementation path as its first argument and loads that implementation into a fresh VM context with any required judge-style types.

Run `python3 scripts/validate_solutions.py` with Java and Node available. The validator checks archive hashes, guide headings, case files, and local harnesses. Review the diagram against its example, verify the correctness argument, and update both the [progress tracker](PROGRESS.md) and root README before committing. Regenerate topic indexes with `python3 scripts/index_topics.py`.

The Pages workflow builds a static site from these Markdown files. To test it locally, install MkDocs 1.6.1 into a virtual environment and run `python3 scripts/build_docs.py`. GitHub Pages needs `GitHub Actions` as its publishing source.
