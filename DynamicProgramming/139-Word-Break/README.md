# Word Break

## Problem Link
[https://leetcode.com/problems/word-break/](https://leetcode.com/problems/word-break/)

## Difficulty
Medium

## Approach
DP: dp[i] = true if s[0..i-1] can be segmented. For each position, check if any prefix is in dict AND remainder is breakable.

## Algorithm
1. dp[0] = true (empty string)
2. For each i from 1 to n:
   - For each j from 0 to i-1:
     - If dp[j] is true AND s[j..i] is in wordDict:
       - dp[i] = true, break
3. Return dp[n]

## Time Complexity
O(n^2 * m) - n = string length, m = avg word length for substring

## Space Complexity
O(n) - dp array + HashSet
