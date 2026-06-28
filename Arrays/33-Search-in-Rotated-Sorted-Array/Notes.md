# Search in Rotated Sorted Array - Notes

## Key Observations
- At most two sorted halves after rotation
- One half is always sorted
- Check if target is within the sorted half's range

## Alternative Approach
Find pivot first, then binary search on correct half. Linear search O(n).

## Interview Tips
- Key insight: one half is ALWAYS sorted
- Be careful with boundary conditions (<=)

## Common Mistakes
- Not handling equal elements at boundaries
- Wrong comparison operators (< vs <=)
