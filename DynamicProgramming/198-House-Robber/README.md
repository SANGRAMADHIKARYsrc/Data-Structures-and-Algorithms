# House Robber

## Problem Link
[https://leetcode.com/problems/house-robber/](https://leetcode.com/problems/house-robber/)

## Difficulty
Medium

## Approach
DP: for each house, max of (skip it + prev max) or (rob it + max excluding adjacent). Only need two previous values.

## Algorithm
1. prev2 = 0 (max excluding last), prev1 = 0 (max including last)
2. For each num:
   - curr = max(prev1, prev2 + num)
   - Shift: prev2 = prev1, prev1 = curr
3. Return prev1

## Time Complexity
O(n) - single pass

## Space Complexity
O(1) - two variables
