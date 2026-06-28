# Insert Interval - Notes

## Key Observations
- Intervals are already sorted
- Overlap condition: interval.start <= newInterval.end
- Merge by taking min of starts, max of ends

## Alternative Approach
Binary search to find insertion point, then merge.

## Interview Tips
- Three-phase approach is clean and easy to explain
- Handle edge cases: insert at beginning, end, or empty list

## Common Mistakes
- Wrong overlap condition
- Not merging all overlapping intervals
