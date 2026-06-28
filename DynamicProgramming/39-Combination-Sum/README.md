# Combination Sum

## Problem Link
[https://leetcode.com/problems/combination-sum/](https://leetcode.com/problems/combination-sum/)

## Difficulty
Medium

## Approach
Backtracking: decision tree where each candidate can be used unlimited times. Start index prevents duplicate combinations.

## Algorithm
1. Backtrack with (remaining, start, current):
   - If remaining == 0: add current to result
   - If remaining < 0: return
   - For i from start to end:
     - Add candidates[i] to current
     - Recurse with (remaining - candidates[i], i) (same i for reuse)
     - Remove last element (backtrack)

## Time Complexity
O(n^(t/m)) - n = candidates, t = target, m = min candidate

## Space Complexity
O(t/m) - recursion depth
