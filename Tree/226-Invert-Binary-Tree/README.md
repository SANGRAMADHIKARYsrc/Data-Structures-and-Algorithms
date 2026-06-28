# Invert Binary Tree

## Problem Link
[https://leetcode.com/problems/invert-binary-tree/](https://leetcode.com/problems/invert-binary-tree/)

## Difficulty
Easy

## Approach
Recursive: swap left and right children, then recursively invert each subtree.

## Algorithm
1. If null, return null
2. Save left in temp
3. left = invert(right)
4. right = invert(temp)
5. Return root

## Time Complexity
O(n) - visit each node

## Space Complexity
O(h) - recursion stack
