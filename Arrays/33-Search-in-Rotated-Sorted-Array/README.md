# Search in Rotated Sorted Array

## Problem Link
[https://leetcode.com/problems/search-in-rotated-sorted-array/](https://leetcode.com/problems/search-in-rotated-sorted-array/)

## Difficulty
Medium

## Approach
Modified binary search: determine which half is sorted, then check if target falls within the sorted range.

## Algorithm
1. left = 0, right = n-1
2. While left <= right:
   - mid = (left + right) / 2
   - If nums[mid] == target, return mid
   - If left half is sorted (nums[left] <= nums[mid]):
     - If target in [nums[left], nums[mid]), search left
     - Else search right
   - Else right half is sorted:
     - If target in (nums[mid], nums[right]], search right
     - Else search left
3. Return -1

## Time Complexity
O(log n) - binary search

## Space Complexity
O(1) - constant space
