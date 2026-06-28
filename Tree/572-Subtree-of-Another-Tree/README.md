# Subtree of Another Tree

## Problem Link
[https://leetcode.com/problems/subtree-of-another-tree/](https://leetcode.com/problems/subtree-of-another-tree/)

## Difficulty
Easy

## Approach
Traverse tree s, at each node check if the subtree rooted there equals tree t using isSameTree.

## Algorithm
1. If root is null, return false
2. If isSame(root, subRoot), return true
3. Recursively check left and right subtrees
4. isSame: standard same-tree comparison

## Time Complexity
O(m * n) - m nodes in s, n nodes in t

## Space Complexity
O(h) - recursion stack
