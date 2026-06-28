# Contains Duplicate - Notes

## Key Observations
- HashSet.add() returns false if element already exists
- Can early return on first duplicate found

## Alternative Approach
Sort array first O(n log n) then check adjacent elements. Brute force O(n^2) nested loops.

## Interview Tips
- Simplest HashSet problem, good warm-up
- Mention trade-off between time and space

## Common Mistakes
- Using HashMap when HashSet suffices
- Not leveraging add() return value
