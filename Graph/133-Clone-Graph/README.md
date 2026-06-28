# Clone Graph

## Problem Link
[https://leetcode.com/problems/clone-graph/](https://leetcode.com/problems/clone-graph/)

## Difficulty
Medium

## Approach
Recursive DFS: create clone of each node, use HashMap to track visited nodes and avoid infinite loops.

## Algorithm
1. If node is null, return null
2. If node already cloned (in map), return clone
3. Create new clone node
4. Add to visited map
5. Recursively clone each neighbor and add to clone's neighbors
6. Return clone

## Time Complexity
O(V + E) - visit each node and edge once

## Space Complexity
O(V) - HashMap + recursion stack
