# Insert Interval

## Problem Link
[https://leetcode.com/problems/insert-interval/](https://leetcode.com/problems/insert-interval/)

## Difficulty
Medium

## Approach
Three phases: add all intervals before newInterval, merge overlapping intervals with newInterval, add remaining intervals.

## Algorithm
1. Add all intervals ending before newInterval starts
2. Merge all overlapping intervals with newInterval
3. Add remaining intervals
4. Return result

## Time Complexity
O(n) - single pass

## Space Complexity
O(n) - result list
