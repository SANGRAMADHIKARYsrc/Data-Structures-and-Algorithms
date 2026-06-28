# Find Minimum in Rotated Sorted Array

## Problem Link
[https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/)

## Difficulty
Medium

## Approach
Binary search: compare mid with right boundary. If mid > right, minimum is in right half. Otherwise, minimum is in left half (including mid).

## Algorithm
1. left = 0, right = n-1
2. While left < right:
   - mid = left + (right - left) / 2
   - If nums[mid] > nums[right]: left = mid + 1
   - Else: right = mid
3. Return nums[left]

## Time Complexity
O(log n) - binary search

## Space Complexity
O(1) - constant space
