# Group Anagrams

## Problem Link
[https://leetcode.com/problems/group-anagrams/](https://leetcode.com/problems/group-anagrams/)

## Difficulty
Medium

## Approach
Use character frequency count as HashMap key. All anagrams produce the same frequency count.

## Algorithm
1. For each string:
   - Count frequency of each char (26-char array)
   - Convert count array to string key
   - Group by key in HashMap
2. Return all groups

## Time Complexity
O(n * k) - n strings, k = max string length

## Space Complexity
O(n * k) - HashMap storage
