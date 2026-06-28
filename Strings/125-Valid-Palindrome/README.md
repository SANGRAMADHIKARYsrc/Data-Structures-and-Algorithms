# Valid Palindrome

## Problem Link
[https://leetcode.com/problems/valid-palindrome/](https://leetcode.com/problems/valid-palindrome/)

## Difficulty
Easy

## Approach
Two pointers from both ends. Skip non-alphanumeric characters. Compare lowercase versions.

## Algorithm
1. left = 0, right = n-1
2. While left < right:
   - Skip non-alphanumeric from left
   - Skip non-alphanumeric from right
   - Compare lowercase chars
   - If mismatch, return false
3. Return true

## Time Complexity
O(n) - single pass

## Space Complexity
O(1) - two pointers
