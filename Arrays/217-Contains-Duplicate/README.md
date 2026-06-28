# Contains Duplicate

## Problem Link
[https://leetcode.com/problems/contains-duplicate/](https://leetcode.com/problems/contains-duplicate/)

## Difficulty
Easy

## Approach
Use a HashSet to track seen numbers. If insertion fails (already exists), duplicate found.

## Algorithm
1. Create HashSet
2. For each num in array:
   - Try to add to set
   - If add returns false, return true (duplicate)
3. Return false

## Time Complexity
O(n) - single pass

## Space Complexity
O(n) - HashSet storage
