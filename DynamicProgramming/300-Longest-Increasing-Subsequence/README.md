# Longest Increasing Subsequence

## Problem Link
[https://leetcode.com/problems/longest-increasing-subsequence/](https://leetcode.com/problems/longest-increasing-subsequence/)

## Difficulty
Medium

## Approach
DP: dp[i] = length of longest increasing subsequence ending at index i. For each element, check all previous elements.

## Algorithm
1. dp array filled with 1 (each element is a subsequence of length 1)
2. For each i from 1 to n-1:
   - For each j from 0 to i-1:
     - If nums[j] < nums[i]: dp[i] = max(dp[i], dp[j] + 1)
   - Update maxLen
3. Return maxLen

## Time Complexity
O(n^2) - nested loops

## Space Complexity
O(n) - dp array
