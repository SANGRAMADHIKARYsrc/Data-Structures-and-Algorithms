# Number of 1 Bits

## Problem Link
[https://leetcode.com/problems/number-of-1-bits/](https://leetcode.com/problems/number-of-1-bits/)

## Difficulty
Easy

## Approach
Check each bit using AND with 1, then unsigned right shift. Count the 1 bits.

## Algorithm
1. count = 0
2. While n != 0:
   - count += (n AND 1)
   - n >>>= 1 (unsigned right shift)
3. Return count

## Time Complexity
O(1) - at most 32 iterations

## Space Complexity
O(1) - constant space
