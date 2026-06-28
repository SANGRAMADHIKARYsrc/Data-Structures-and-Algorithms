# Merge Intervals - Notes

## Key Observations
- Sorting ensures overlapping intervals are adjacent
- Only need to compare with last merged interval
- Overlap check: current.start <= last.end

## Alternative Approach
Graph-based: connect overlapping intervals, find connected components. Less efficient.

## Interview Tips
- Sorting is key for interval problems
- Common pattern for interval merging

## Common Mistakes
- Not sorting first
- Using < instead of <= for overlap check
- Forgetting to take max of ends when merging
