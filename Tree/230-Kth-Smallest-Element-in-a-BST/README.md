# Kth Smallest Element in a BST

## Problem Link
[https://leetcode.com/problems/kth-smallest-element-in-a-bst/](https://leetcode.com/problems/kth-smallest-element-in-a-bst/)

## Difficulty
Medium

## Approach
Iterative in-order traversal. BST in-order gives sorted order. Return kth element encountered.

## Algorithm
1. Stack for iterative in-order
2. Go left until null, push to stack
3. Pop, increment count
4. If count == k, return value
5. Go right, repeat

## Time Complexity
O(H + k) - H = height, k = target

## Space Complexity
O(H) - stack
