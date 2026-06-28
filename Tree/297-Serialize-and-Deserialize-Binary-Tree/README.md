# Serialize and Deserialize Binary Tree

## Problem Link
[https://leetcode.com/problems/serialize-and-deserialize-binary-tree/](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/)

## Difficulty
Hard

## Approach
BFS: serialize every node including nulls. Deserialize by processing pairs of children for each dequeued parent.

## Algorithm
1. Serialize: BFS, add each node value (or 'null') to string
2. Deserialize: parse values, BFS queue of parents
   - For each parent, next two values are its left and right children
   - Add non-null children to queue

## Time Complexity
O(n) - visit each node

## Space Complexity
O(n) - string and queue
