# Sum of Two Integers

## Problem Link
[https://leetcode.com/problems/sum-of-two-integers/](https://leetcode.com/problems/sum-of-two-integers/)

## Difficulty
Medium

## Approach
Use XOR for addition without carry, AND + left shift for carry. Repeat until carry is zero.

## Algorithm
1. While b != 0:
   - carry = (a AND b) << 1
   - a = a XOR b (sum without carry)
   - b = carry
2. Return a

## Time Complexity
O(1) - at most 32 iterations for 32-bit integers

## Space Complexity
O(1) - constant space
