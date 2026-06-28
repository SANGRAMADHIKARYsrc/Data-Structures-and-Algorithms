# Missing Number

## Problem Link
[https://leetcode.com/problems/missing-number/](https://leetcode.com/problems/missing-number/)

## Difficulty
Easy

## Approach
Compute expected sum of 0..n using formula, subtract actual sum. Difference is the missing number.

## Algorithm
1. expectedSum = n * (n + 1) / 2
2. actualSum = sum of all elements
3. Return expectedSum - actualSum

## Time Complexity
O(n) - single pass

## Space Complexity
O(1) - constant space
