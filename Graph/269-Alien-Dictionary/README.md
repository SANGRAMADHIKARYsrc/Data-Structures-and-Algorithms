# Alien Dictionary

## Problem Link
[https://leetcode.com/problems/alien-dictionary/](https://leetcode.com/problems/alien-dictionary/)

## Difficulty
Hard

## Approach
Build directed graph from adjacent word pairs (first differing char gives an edge). Topological sort to determine order.

## Algorithm
1. Initialize adjacency list and in-degree for each unique char
2. Compare adjacent words to find ordering edges
3. Edge case: if w1 is prefix of w2 but longer, invalid
4. Topological sort (BFS with in-degree):
   - Start with in-degree 0 nodes
   - Process and reduce neighbors' in-degrees
5. If result includes all chars, valid order; else cycle exists

## Time Complexity
O(C) - C = total characters across all words

## Space Complexity
O(U + min(U^2, N)) - U = unique chars, N = word pairs
