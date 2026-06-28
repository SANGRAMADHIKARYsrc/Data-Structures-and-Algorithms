# Maximum Product Subarray

## Problem Link
[https://leetcode.com/problems/maximum-product-subarray/](https://leetcode.com/problems/maximum-product-subarray/)

## Difficulty
Medium

## Approach
Track both max and min products at each position. Min product can become max when multiplied by negative number.

## Algorithm
1. result = nums[0], curMax = 1, curMin = 1
2. For each num:
   - temp = curMax * num
   - curMax = max(num, temp, curMin * num)
   - curMin = min(num, temp, curMin * num)
   - result = max(result, curMax)
3. Return result

## Time Complexity
O(n) - single pass

## Space Complexity
O(1) - constant space
