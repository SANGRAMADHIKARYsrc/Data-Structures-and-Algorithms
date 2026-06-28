# Longest Consecutive Sequence

## Problem Link
[https://leetcode.com/problems/longest-consecutive-sequence/](https://leetcode.com/problems/longest-consecutive-sequence/)

## Difficulty
Medium

## Approach
Add all numbers to HashSet. For each number that is the START of a sequence (num-1 doesn't exist), count consecutive numbers forward.

## Algorithm
1. Add all numbers to HashSet
2. For each num in set:
   - If num-1 NOT in set (start of sequence):
     - Count consecutive: num+1, num+2, ...
     - Update longest
3. Return longest

## Time Complexity
O(n) - each element visited at most twice

## Space Complexity
O(n) - HashSet storage
