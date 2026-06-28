# Unique Paths

## Problem Link
[https://leetcode.com/problems/unique-paths/](https://leetcode.com/problems/unique-paths/)

## Difficulty
Medium

## Approach
DP: paths to each cell = paths from above + paths from left. Optimize space by only storing one row.

## Algorithm
1. Initialize dp row with all 1s (first row has 1 path each)
2. For each row i from 1 to m-1:
   - For each col j from 1 to n-1:
     - dp[j] += dp[j-1] (current = above + left)
3. Return dp[n-1]

## Time Complexity
O(m * n) - fill grid

## Space Complexity
O(n) - single row optimization
