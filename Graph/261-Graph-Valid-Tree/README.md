# Graph Valid Tree

## Problem Link
[https://leetcode.com/problems/graph-valid-tree/](https://leetcode.com/problems/graph-valid-tree/)

## Difficulty
Medium

## Approach
A valid tree has exactly n-1 edges and is connected. Check edge count, then BFS/DFS to verify connectivity.

## Algorithm
1. If edges != n-1, return false (not a tree)
2. Build adjacency list
3. BFS from node 0
4. If visited count == n, tree is connected
5. Return true

## Time Complexity
O(V + E) - BFS traversal

## Space Complexity
O(V + E) - adjacency list + visited set
