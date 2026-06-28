# Non-Overlapping Intervals

## Problem Link
[https://leetcode.com/problems/non-overlapping-intervals/](https://leetcode.com/problems/non-overlapping-intervals/)

## Difficulty
Medium

## Approach
Greedy: sort by end time. Keep intervals that don't overlap, count removals. Sorting by end time maximizes non-overlapping intervals.

## Algorithm
1. Sort intervals by end time
2. prevEnd = MIN_VALUE, count = 0
3. For each interval:
   - If start >= prevEnd: keep it, update prevEnd
   - Else: count++ (remove it)
4. Return count

## Time Complexity
O(n log n) - sorting

## Space Complexity
O(1) - constant space (excluding sort)
