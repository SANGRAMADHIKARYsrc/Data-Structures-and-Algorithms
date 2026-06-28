# Valid Anagram

## Problem Link
[https://leetcode.com/problems/valid-anagram/](https://leetcode.com/problems/valid-anagram/)

## Difficulty
Easy

## Approach
Count frequency of each char in s, decrement for t. If all counts are zero, it's an anagram.

## Algorithm
1. If lengths differ, return false
2. Count array of 26 chars
3. For each char: increment for s, decrement for t
4. If all counts are 0, return true

## Time Complexity
O(n) - single pass

## Space Complexity
O(1) - 26-char array
