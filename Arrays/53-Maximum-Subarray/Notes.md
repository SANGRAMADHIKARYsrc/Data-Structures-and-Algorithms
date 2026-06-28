# Maximum Subarray - Notes

## Key Observations
- Negative prefix sum is never beneficial
- Dynamic programming: compute max sum ending at each position
- Kadane's algorithm is a classic DP technique

## Alternative Approach
Divide and conquer O(n log n). Brute force O(n^2) or O(n^3).

## Interview Tips
- Know Kadane's algorithm by name
- Can extend to return subarray indices
- Follow-up: what if array is circular?

## Common Mistakes
- Initializing maxSum to 0 (fails for all-negative arrays)
- Not resetting curSum when it goes negative
