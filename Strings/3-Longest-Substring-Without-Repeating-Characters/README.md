# Longest Substring Without Repeating Characters

## Problem Link
[https://leetcode.com/problems/longest-substring-without-repeating-characters/](https://leetcode.com/problems/longest-substring-without-repeating-characters/)

## Difficulty
Medium

## Approach
Sliding window: expand right, if duplicate found, shrink left until no duplicates. Track max window size.

## Algorithm
1. HashSet for current window chars, left = 0
2. For each right:
   - While char at right is in set: remove char at left, left++
   - Add char at right to set
   - Update maxLen = max(maxLen, right - left + 1)
3. Return maxLen

## Time Complexity
O(n) - each char added/removed at most once

## Space Complexity
O(min(n, m)) - m = charset size
