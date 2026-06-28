# Find Minimum in Rotated Sorted Array - Notes

## Key Observations
- Array has at most two sorted subarrays
- Pivot point is where rotation happened
- Compare with right boundary, not left

## Alternative Approach
Linear scan O(n). Can also compare with nums[0] to find pivot.

## Interview Tips
- Guaranteed no duplicates in this version
- Follow-up: with duplicates, worst case becomes O(n)

## Common Mistakes
- Comparing with left boundary instead of right
- Using left <= right (should be left < right for this pattern)
