# Decode Ways

## Problem Link
[https://leetcode.com/problems/decode-ways/](https://leetcode.com/problems/decode-ways/)

## Difficulty
Medium

## Approach
DP: at each position, check if current digit can be decoded alone (1-9) and if current+previous form valid two-digit code (10-26).

## Algorithm
1. If first char is '0', return 0
2. prev2 = 1, prev1 = 1
3. For each i from 1 to n-1:
   - curr = 0
   - If one-digit (1-9): curr += prev1
   - If two-digit (10-26): curr += prev2
   - Shift prev2, prev1
4. Return prev1

## Time Complexity
O(n) - single pass

## Space Complexity
O(1) - two variables
