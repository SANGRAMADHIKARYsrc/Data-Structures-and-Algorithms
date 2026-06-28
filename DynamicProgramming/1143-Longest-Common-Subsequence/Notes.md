# Longest Common Subsequence - Notes

## Key Observations
- Classic 2D DP problem
- Characters match: diagonal + 1
- Characters differ: max of top or left cell

## Alternative Approach
Recursive with memoization (top-down). Space optimization: only need previous row.

## Interview Tips
- Draw the DP table for small examples
- Foundation for edit distance, diff algorithms

## Common Mistakes
- Off-by-one: dp indices are 1-based, string indices are 0-based
- Forgetting base case (empty string has LCS = 0)
