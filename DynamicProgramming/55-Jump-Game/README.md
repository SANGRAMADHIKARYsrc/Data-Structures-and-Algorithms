# Jump Game

## Problem Link
[https://leetcode.com/problems/jump-game/](https://leetcode.com/problems/jump-game/)

## Difficulty
Medium

## Approach
Greedy backwards: start from end, if current position can reach goal, update goal to current position. Check if goal reaches index 0.

## Algorithm
1. goal = last index
2. Iterate backwards from n-2 to 0:
   - If i + nums[i] >= goal: goal = i
3. Return goal == 0

## Time Complexity
O(n) - single backward pass

## Space Complexity
O(1) - constant space
