# Counting Bits

## Problem Link
[https://leetcode.com/problems/counting-bits/](https://leetcode.com/problems/counting-bits/)

## Difficulty
Easy

## Approach
DP: result[i] = 1 + result[i - offset], where offset is the largest power of 2 <= i.

## Algorithm
1. Create result array of size n+1
2. offset = 1
3. For i from 1 to n:
   - If offset * 2 == i, update offset = i
   - result[i] = 1 + result[i - offset]
4. Return result

## Time Complexity
O(n) - single pass

## Space Complexity
O(n) - result array
