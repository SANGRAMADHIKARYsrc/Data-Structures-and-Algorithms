# Lowest Common Ancestor of a BST

## Problem Link
[https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/)

## Difficulty
Medium

## Approach
Use BST property: if both p and q are less than root, LCA is in left subtree. If both greater, right subtree. Otherwise, root is LCA.

## Algorithm
1. While root not null:
   - If both p, q < root: go left
   - If both p, q > root: go right
   - Else: root is LCA (split point)
2. Return root

## Time Complexity
O(h) - traverse height of tree

## Space Complexity
O(1) - iterative
