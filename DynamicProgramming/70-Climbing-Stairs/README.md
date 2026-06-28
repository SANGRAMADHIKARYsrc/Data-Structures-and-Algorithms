# Climbing Stairs

## Problem Link
[https://leetcode.com/problems/climbing-stairs/](https://leetcode.com/problems/climbing-stairs/)

## Difficulty
Easy

## Approach
Fibonacci-like: ways(n) = ways(n-1) + ways(n-2). Use two variables to track previous two values.

## Algorithm
1. Base cases: n=1 -> 1, n=2 -> 2
2. For i from 3 to n:
   - curr = prev1 + prev2
   - Shift: prev2 = prev1, prev1 = curr
3. Return prev1

## Time Complexity
O(n) - linear iteration

## Space Complexity
O(1) - two variables
