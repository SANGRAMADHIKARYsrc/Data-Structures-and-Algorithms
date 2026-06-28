# Container With Most Water

## Problem Link
[https://leetcode.com/problems/container-with-most-water/](https://leetcode.com/problems/container-with-most-water/)

## Difficulty
Medium

## Approach
Two pointers starting at both ends. Move the pointer with smaller height inward, since moving the taller one can only decrease area.

## Algorithm
1. left = 0, right = n-1, maxArea = 0
2. While left < right:
   - area = min(height[left], height[right]) * (right - left)
   - maxArea = max(maxArea, area)
   - Move pointer with smaller height inward
3. Return maxArea

## Time Complexity
O(n) - single pass with two pointers

## Space Complexity
O(1) - constant space
