# Non-Overlapping Intervals - Notes

## Key Observations
- Sort by end time for greedy approach
- Equivalent to: find max non-overlapping intervals, subtract from total
- Greedy choice: always pick interval ending earliest

## Alternative Approach
DP approach: compute max non-overlapping intervals ending at each position.

## Interview Tips
- Sort by END time, not start time
- Classic activity selection / interval scheduling problem

## Common Mistakes
- Sorting by start time instead of end time
- Using strict > instead of >= for non-overlap check
