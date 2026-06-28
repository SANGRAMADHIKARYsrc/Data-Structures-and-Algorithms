# Longest Repeating Character Replacement

## Problem Link
[https://leetcode.com/problems/longest-repeating-character-replacement/](https://leetcode.com/problems/longest-repeating-character-replacement/)

## Difficulty
Medium

## Approach
Sliding window: track count of most frequent char in window. If (window_size - maxCount > k), shrink window.

## Algorithm
1. count array for 26 uppercase chars
2. For each right:
   - Increment count of char at right
   - Update maxCount
   - While windowSize - maxCount > k: shrink from left
   - Update maxLen
3. Return maxLen

## Time Complexity
O(n) - single pass

## Space Complexity
O(1) - 26-char array
