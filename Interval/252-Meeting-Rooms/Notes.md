# Meeting Rooms - Notes

## Key Observations
- After sorting by start time, only need to check adjacent pairs
- If second meeting starts before first ends, overlap exists
- No need to check non-adjacent pairs

## Alternative Approach
Brute force: check all pairs O(n^2).

## Interview Tips
- Simple sorting problem
- Foundation for Meeting Rooms II

## Common Mistakes
- Not sorting first
- Using <= instead of < for overlap check (meetings can be back-to-back)
