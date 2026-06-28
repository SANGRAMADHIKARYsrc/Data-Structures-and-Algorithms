# Longest Common Subsequence

## Problem Link
[https://leetcode.com/problems/longest-common-subsequence/](https://leetcode.com/problems/longest-common-subsequence/)

## Difficulty
Medium

## Approach
2D DP: if characters match, extend LCS by 1. Otherwise, take max of excluding either character.

## Algorithm
1. Create (m+1) x (n+1) dp table
2. For each i, j:
   - If chars match: dp[i][j] = dp[i-1][j-1] + 1
   - Else: dp[i][j] = max(dp[i-1][j], dp[i][j-1])
3. Return dp[m][n]

## Time Complexity
O(m * n) - fill entire table

## Space Complexity
O(m * n) - 2D dp table (can optimize to O(min(m,n)))
