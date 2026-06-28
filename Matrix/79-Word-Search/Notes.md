# Word Search - Notes

## Key Observations
- Backtracking: mark cell visited, restore after recursion
- Using '#' to mark visited avoids extra boolean array
- Short-circuit with || operator

## Alternative Approach
Separate visited boolean array (more space, cleaner code).

## Interview Tips
- Backtracking is essential: restore cell state
- Short-circuit evaluation helps performance

## Common Mistakes
- Not restoring cell after DFS (marks stay permanently)
- Using separate visited array but forgetting to reset it
