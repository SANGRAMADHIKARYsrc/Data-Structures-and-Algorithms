# Validate Binary Search Tree

## Problem Link
[https://leetcode.com/problems/validate-binary-search-tree/](https://leetcode.com/problems/validate-binary-search-tree/)

## Difficulty
Medium

## Approach
Pass valid range (min, max) to each node. Left child must be in (min, node.val), right child in (node.val, max).

## Algorithm
1. validate(node, min, max):
   - If null: return true
   - If val <= min or val >= max: return false
   - Recurse: left with (min, val), right with (val, max)
2. Initial call: validate(root, LONG_MIN, LONG_MAX)

## Time Complexity
O(n) - visit each node

## Space Complexity
O(h) - recursion stack
