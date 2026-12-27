# Striver DSA Practice

Daily Data Structures & Algorithms practice solutions organized by topic following the Striver A2Z DSA Sheet structure.

## Folder Structure

```text
Striver_DSA/
├── 01_Patterns/
│   └── SquareStarPattern.c
├── 02_Basic_Math/
│   ├── DigitCount.java
│   └── DigitOccurance3895.java
├── .gitignore
└── README.md
```

> Use two-digit numbered prefixes for new topic folders so GitHub keeps them in order as your repo grows (for example: `03_Recursion/`, `04_Hashing/`, `05_Sorting/`, `06_Arrays/`).

## Progress Tracker

| # | Topic | Problem | Language | File | Notes / Link |
| - | ----- | ------- | -------- | ---- | ------------ |
| 1 | Patterns | Square Star Pattern | C | [SquareStarPattern.c](01_Patterns/SquareStarPattern.c) | Striver Pattern 1 |
| 2 | Basic Math | Count Digits | Java | [DigitCount.java](02_Basic_Math/DigitCount.java) | Counts total digits in `n` |
| 3 | Basic Math | Count Digit Appearances | Java | [DigitOccurance3895.java](02_Basic_Math/DigitOccurance3895.java) | [LeetCode 3895](https://leetcode.com/problems/count-digit-appearances/) |

## Daily Workflow

1. Create a folder for the topic (if it doesn't exist yet), e.g., `03_Recursion/`.
2. Save your source file (`.c`, `.java`, `.cpp`, `.py`) inside that folder. For Java, keep the filename identical to the `public class` name.
3. Update the Progress Tracker table above (optional, keeps the repo easy to browse).
4. Commit and push your changes (compiled files like `.class` and `.exe` are automatically ignored by `.gitignore`):

```bash
git status
git add .
git commit -m "feat(topic): add ProblemName solution"
git push
```

### Commit Message Format

- `feat(basic-math): add ReverseNumber solution` — new problem solution
- `fix(patterns): handle edge case in SquareStarPattern` — bug fix or improvement
- `refactor(arrays): reorganize folder names` — cleanup or renaming
- `docs: update progress tracker in README` — README or notes update
