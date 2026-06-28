# Maximum Depth of Binary Tree

## Problem Link
[https://leetcode.com/problems/maximum-depth-of-binary-tree/](https://leetcode.com/problems/maximum-depth-of-binary-tree/)

## Difficulty
Easy

## Approach
Recursive DFS: depth = 1 + max(left depth, right depth). Base case: null node has depth 0.

## Algorithm
1. If root is null, return 0
2. Return 1 + max(maxDepth(left), maxDepth(right))

## Time Complexity
O(n) - visit each node once

## Space Complexity
O(h) - recursion stack, h = height
