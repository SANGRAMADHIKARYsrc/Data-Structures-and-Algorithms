# Maximum Subarray

## Problem Link
[https://leetcode.com/problems/maximum-subarray/](https://leetcode.com/problems/maximum-subarray/)

## Difficulty
Medium

## Approach
Kadane's Algorithm: if previous subarray sum is negative, discard it and start fresh. Track running sum and global max.

## Algorithm
1. maxSum = nums[0], curSum = 0
2. For each num:
   - If curSum < 0, reset to 0
   - curSum += num
   - maxSum = max(maxSum, curSum)
3. Return maxSum

## Time Complexity
O(n) - single pass

## Space Complexity
O(1) - constant space
