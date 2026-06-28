# House Robber II

## Problem Link
[https://leetcode.com/problems/house-robber-ii/](https://leetcode.com/problems/house-robber-ii/)

## Difficulty
Medium

## Approach
Houses are in a circle. Run House Robber on two subarrays: excluding first house, and excluding last house. Take max.

## Algorithm
1. If only 1 house, return nums[0]
2. Run House Robber on nums[0..n-2] (exclude last)
3. Run House Robber on nums[1..n-1] (exclude first)
4. Return max of both results

## Time Complexity
O(n) - two linear passes

## Space Complexity
O(1) - constant space
