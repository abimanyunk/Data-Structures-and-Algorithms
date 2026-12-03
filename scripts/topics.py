"""Assign each archive entry one browsable home in the numbered curriculum."""

TOPICS = {
    "01-arrays": "Arrays and general problems",
    "02-hashing": "Hashing",
    "03-two-pointers": "Two pointers",
    "04-sliding-window": "Sliding window",
    "05-prefix-sum": "Prefix sum",
    "06-binary-search": "Binary search",
    "07-linked-list": "Linked lists",
    "08-stack-and-queue": "Stacks and queues",
    "09-recursion": "Recursion",
    "10-backtracking": "Backtracking",
    "11-trees": "Trees",
    "12-heaps": "Heaps",
    "13-graphs": "Graphs",
    "14-greedy": "Greedy",
    "15-dynamic-programming": "Dynamic programming",
    "16-tries": "Tries",
    "17-bit-manipulation": "Bit manipulation",
}

# Prefer more specific patterns when the export supplies several tags.
TAG_PRIORITY = (
    ("07-linked-list", {"linked-list", "doubly-linked-list"}),
    ("16-tries", {"trie"}),
    ("04-sliding-window", {"sliding-window"}),
    ("13-graphs", {"graph", "union-find", "shortest-path", "topological-sort"}),
    ("11-trees", {"tree", "binary-tree", "binary-search-tree"}),
    ("10-backtracking", {"backtracking"}),
    ("15-dynamic-programming", {"dynamic-programming", "memoization"}),
    ("12-heaps", {"heap-priority-queue"}),
    ("08-stack-and-queue", {"stack", "queue", "monotonic-stack", "monotonic-queue"}),
    ("06-binary-search", {"binary-search"}),
    ("05-prefix-sum", {"prefix-sum"}),
    ("03-two-pointers", {"two-pointers"}),
    ("17-bit-manipulation", {"bit-manipulation"}),
    ("14-greedy", {"greedy"}),
    ("02-hashing", {"hash-table", "hash-function"}),
    ("09-recursion", {"recursion", "divide-and-conquer"}),
)


def topic_for(record):
    if record["titleSlug"] == "two-sum":
        return "02-hashing"
    tags = {tag["slug"] for tag in record["topicTags"]}
    return next((topic for topic, related in TAG_PRIORITY if tags & related), "01-arrays")
