# Longest Increasing Subsequence - Notes

## Key Observations
- dp[i] = LIS length that MUST end with nums[i]
- Current number extends any previous LIS where last element is smaller
- Can be optimized to O(n log n) with patience sorting

## Alternative Approach
O(n log n) with binary search: maintain sorted tails array, use binary search to find insertion point.

## Interview Tips
- O(n^2) is acceptable for interviews, mention O(n log n) optimization
- Patience sorting analogy is helpful

## Common Mistakes
- Not initializing dp with 1s
- Forgetting to track global max (not just dp[n-1])
