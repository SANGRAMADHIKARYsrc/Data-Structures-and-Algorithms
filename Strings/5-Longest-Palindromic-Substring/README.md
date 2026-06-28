# Longest Palindromic Substring

## Problem Link
[https://leetcode.com/problems/longest-palindromic-substring/](https://leetcode.com/problems/longest-palindromic-substring/)

## Difficulty
Medium

## Approach
Expand around center: for each character, expand outward checking for palindrome. Handle both odd and even length palindromes.

## Algorithm
1. For each index i:
   - Expand from (i, i) for odd-length palindrome
   - Expand from (i, i+1) for even-length palindrome
   - Track longest found
2. Return longest substring

## Time Complexity
O(n^2) - n centers, each expands up to n

## Space Complexity
O(1) - constant space
