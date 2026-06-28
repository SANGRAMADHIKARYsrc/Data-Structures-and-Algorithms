# Unique Paths - Notes

## Key Observations
- Only move right or down
- First row and first column all have 1 path
- Space optimization: only need previous row, which is dp[j] before update

## Alternative Approach
Full 2D grid. Math: C(m+n-2, m-1) combinatorics formula.

## Interview Tips
- Mention the math solution as O(1) space alternative
- Foundation for Unique Paths II (with obstacles)

## Common Mistakes
- Not initializing first row/column correctly
- Off-by-one in grid dimensions
