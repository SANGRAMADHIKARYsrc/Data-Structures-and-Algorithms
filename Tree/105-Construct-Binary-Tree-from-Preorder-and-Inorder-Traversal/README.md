# Construct Binary Tree from Preorder and Inorder Traversal

## Problem Link
[https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/)

## Difficulty
Medium

## Approach
First element in preorder is root. Find root in inorder: left side = left subtree, right side = right subtree. Recurse.

## Algorithm
1. Map inorder values to indices for O(1) lookup
2. Use preIdx to track current root in preorder
3. For each call:
   - Root = preorder[preIdx++]
   - Find root position in inorder
   - Left subtree = inorder[inLeft..rootIdx-1]
   - Right subtree = inorder[rootIdx+1..inRight]
4. Build left first, then right (matches preorder)

## Time Complexity
O(n) - visit each node, O(1) lookup

## Space Complexity
O(n) - HashMap + recursion stack
