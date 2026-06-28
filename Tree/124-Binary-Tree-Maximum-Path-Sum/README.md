# Binary Tree Maximum Path Sum

## Problem Link
[https://leetcode.com/problems/binary-tree-maximum-path-sum/](https://leetcode.com/problems/binary-tree-maximum-path-sum/)

## Difficulty
Hard

## Approach
DFS returns max path sum WITHOUT split. Inside DFS, update global max WITH split (through current node connecting left and right).

## Algorithm
1. Global maxSum = MIN_VALUE
2. DFS helper returns max single-branch sum:
   - leftMax = max(0, dfs(left)) (ignore negative)
   - rightMax = max(0, dfs(right))
   - Update maxSum = max(maxSum, val + leftMax + rightMax) (with split)
   - Return val + max(leftMax, rightMax) (without split)

## Time Complexity
O(n) - visit each node

## Space Complexity
O(h) - recursion stack
