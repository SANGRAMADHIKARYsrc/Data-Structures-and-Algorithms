# Word Search

## Problem Link
[https://leetcode.com/problems/word-search/](https://leetcode.com/problems/word-search/)

## Difficulty
Medium

## Approach
DFS from each cell. Mark current cell as visited during search, restore it on backtrack.

## Algorithm
1. For each cell, start DFS if first char matches
2. DFS(r, c, idx):
   - If idx == word.length: found
   - If out of bounds or char mismatch: return false
   - Mark cell as visited (temp char)
   - Recurse in 4 directions with idx+1
   - Restore cell (backtrack)
   - Return result

## Time Complexity
O(m * n * 4^L) - L = word length

## Space Complexity
O(L) - recursion depth
