# Binary Tree Level Order Traversal

## Problem Link
[https://leetcode.com/problems/binary-tree-level-order-traversal/](https://leetcode.com/problems/binary-tree-level-order-traversal/)

## Difficulty
Medium

## Approach
BFS with queue. Process nodes level by level using queue size to determine level boundaries.

## Algorithm
1. If root null, return empty
2. Queue with root
3. While queue not empty:
   - size = queue.size() (current level count)
   - Process 'size' nodes, add children to queue
   - Add level list to result
4. Return result

## Time Complexity
O(n) - visit each node

## Space Complexity
O(n) - queue holds at most one level
