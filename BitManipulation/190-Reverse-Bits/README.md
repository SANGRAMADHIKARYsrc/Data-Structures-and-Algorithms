# Reverse Bits

## Problem Link
[https://leetcode.com/problems/reverse-bits/](https://leetcode.com/problems/reverse-bits/)

## Difficulty
Easy

## Approach
Extract each bit from right to left, place it into result from left to right. Process all 32 bits.

## Algorithm
1. result = 0
2. For 32 iterations:
   - Left shift result by 1
   - OR result with last bit of n (n AND 1)
   - Unsigned right shift n by 1
3. Return result

## Time Complexity
O(1) - always 32 iterations

## Space Complexity
O(1) - constant space
