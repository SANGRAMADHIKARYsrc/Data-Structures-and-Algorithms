# Pacific Atlantic Water Flow

## Problem Link
[https://leetcode.com/problems/pacific-atlantic-water-flow/](https://leetcode.com/problems/pacific-atlantic-water-flow/)

## Difficulty
Medium

## Approach
Reverse DFS: instead of flowing water downhill from each cell, flow uphill from ocean borders. Find cells reachable by both oceans.

## Algorithm
1. DFS from Pacific border cells (top row, left col)
2. DFS from Atlantic border cells (bottom row, right col)
3. Water flows uphill (reverse: neighbor >= current)
4. Find intersection of cells reachable by both
5. Return intersection

## Time Complexity
O(m * n) - each cell visited at most twice

## Space Complexity
O(m * n) - visited sets
