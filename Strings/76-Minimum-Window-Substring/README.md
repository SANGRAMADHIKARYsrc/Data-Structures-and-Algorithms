# Minimum Window Substring

## Problem Link
[https://leetcode.com/problems/minimum-window-substring/](https://leetcode.com/problems/minimum-window-substring/)

## Difficulty
Hard

## Approach
Sliding window: expand right until valid (all chars of T covered), then shrink left to minimize. Track 'have' vs 'required' unique char counts.

## Algorithm
1. Count required chars from T
2. Expand right: add char, if count matches need, increment 'have'
3. While have == required (valid window):
   - Update minimum window
   - Shrink from left: remove char, if count drops below need, decrement 'have'
4. Return minimum window

## Time Complexity
O(m + n) - m = |s|, n = |t|

## Space Complexity
O(m + n) - two HashMaps
