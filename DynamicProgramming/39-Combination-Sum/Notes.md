# Combination Sum - Notes

## Key Observations
- Using start index eliminates duplicate combinations
- Same element can be reused (pass i, not i+1)
- Backtrack by removing last element after recursion

## Alternative Approach
DP approach: build combinations bottom-up for each target sum.

## Interview Tips
- Decision tree visualization helps explain approach
- Start index is key to avoiding duplicates

## Common Mistakes
- Not passing start index (generates duplicate combinations)
- Forgetting to make a copy of current list when adding to result
