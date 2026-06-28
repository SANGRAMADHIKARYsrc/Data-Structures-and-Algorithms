# Meeting Rooms

## Problem Link
[https://leetcode.com/problems/meeting-rooms/](https://leetcode.com/problems/meeting-rooms/)

## Difficulty
Easy

## Approach
Sort intervals by start time. Check if any adjacent intervals overlap. If second starts before first ends, can't attend all.

## Algorithm
1. Sort intervals by start time
2. For each pair of adjacent intervals:
   - If intervals[i].start < intervals[i-1].end: return false
3. Return true

## Time Complexity
O(n log n) - sorting

## Space Complexity
O(1) - constant space
