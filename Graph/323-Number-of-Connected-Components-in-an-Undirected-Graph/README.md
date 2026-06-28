# Number of Connected Components in an Undirected Graph

## Problem Link
[https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/](https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/)

## Difficulty
Medium

## Approach
DFS on each unvisited node. Each DFS explores one complete connected component. Count DFS invocations.

## Algorithm
1. Build adjacency list
2. For each node 0 to n-1:
   - If not visited: DFS from it, increment count
3. Return count

## Time Complexity
O(V + E) - visit each node and edge once

## Space Complexity
O(V + E) - adjacency list + visited array
