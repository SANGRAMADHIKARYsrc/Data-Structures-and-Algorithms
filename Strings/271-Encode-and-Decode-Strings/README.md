# Encode and Decode Strings

## Problem Link
[https://leetcode.com/problems/encode-and-decode-strings/](https://leetcode.com/problems/encode-and-decode-strings/)

## Difficulty
Medium

## Approach
Prefix each string with its length followed by a delimiter '#'. Decode by reading length, then extracting that many characters.

## Algorithm
1. Encode: for each string, append 'length#string'
2. Decode: read digits until '#', parse length, extract substring of that length, advance pointer

## Time Complexity
O(n) - n = total characters across all strings

## Space Complexity
O(1) - excluding output
