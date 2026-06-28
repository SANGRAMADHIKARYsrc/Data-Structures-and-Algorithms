# Same Tree

## Problem Link
[https://leetcode.com/problems/same-tree/](https://leetcode.com/problems/same-tree/)

## Difficulty
Easy

## Approach
Recursive DFS: both null = same, one null = different, values must match, then recurse on children.

## Algorithm
1. Both null: return true
2. One null: return false
3. Values different: return false
4. Return isSame(left, left) AND isSame(right, right)

## Time Complexity
O(n) - visit each node once

## Space Complexity
O(h) - recursion stack
