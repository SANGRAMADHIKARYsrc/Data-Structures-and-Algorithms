# 3Sum

## Problem Link
[https://leetcode.com/problems/3sum/](https://leetcode.com/problems/3sum/)

## Difficulty
Medium

## Approach
Sort array, fix first element, use two pointers for remaining two. Skip duplicates for both first element and inner pair.

## Algorithm
1. Sort the array
2. For each i from 0 to n-2:
   - Skip if nums[i] == nums[i-1] (avoid duplicate triplets)
   - left = i+1, right = n-1
   - While left < right:
     - sum = nums[i] + nums[left] + nums[right]
     - If sum == 0: add triplet, skip duplicate left/right
     - If sum < 0: left++
     - If sum > 0: right--

## Time Complexity
O(n^2) - sort O(n log n) + nested iteration O(n^2)

## Space Complexity
O(1) - excluding output
