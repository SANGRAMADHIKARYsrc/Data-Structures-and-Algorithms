# Palindromic Substrings

## Problem Link
[https://leetcode.com/problems/palindromic-substrings/](https://leetcode.com/problems/palindromic-substrings/)

## Difficulty
Medium

## Approach
Same as longest palindromic substring: expand from each center, count palindromes found during expansion.

## Algorithm
1. For each index i:
   - Expand from (i, i): count odd-length palindromes
   - Expand from (i, i+1): count even-length palindromes
   - Each successful expansion = one more palindrome
2. Return total count

## Time Complexity
O(n^2) - n centers, each expands up to n

## Space Complexity
O(1) - constant space
