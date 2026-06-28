# Number of Islands

## Problem Link
[https://leetcode.com/problems/number-of-islands/](https://leetcode.com/problems/number-of-islands/)

## Difficulty
Medium

## Approach
For each unvisited '1', run DFS to mark all connected '1's as visited. Increment island count.

## Algorithm
1. For each cell in grid:
   - If cell is '1':
     - DFS to mark all connected '1's as '0' (visited)
     - Increment count
2. Return count

## Time Complexity
O(m * n) - visit each cell once

## Space Complexity
O(m * n) - recursion stack in worst case
