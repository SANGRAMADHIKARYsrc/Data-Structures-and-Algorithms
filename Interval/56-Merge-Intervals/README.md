# Merge Intervals

## Problem Link
[https://leetcode.com/problems/merge-intervals/](https://leetcode.com/problems/merge-intervals/)

## Difficulty
Medium

## Approach
Sort intervals by start time. If current interval overlaps with last merged interval, extend end. Otherwise, add new interval.

## Algorithm
1. Sort intervals by start time
2. Add first interval to result
3. For each remaining interval:
   - If overlaps with last result (start <= last.end):
     - Extend last.end = max(last.end, current.end)
   - Else: add to result
4. Return result

## Time Complexity
O(n log n) - sorting dominates

## Space Complexity
O(n) - result list
