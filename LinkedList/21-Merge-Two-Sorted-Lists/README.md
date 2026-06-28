# Merge Two Sorted Lists

## Problem Link
[https://leetcode.com/problems/merge-two-sorted-lists/](https://leetcode.com/problems/merge-two-sorted-lists/)

## Difficulty
Easy

## Approach
Use dummy node. Compare heads of both lists, attach smaller one. Append remaining list at end.

## Algorithm
1. Create dummy node, curr = dummy
2. While both lists non-empty:
   - Attach smaller head to curr.next
   - Advance that list
   - Advance curr
3. Attach remaining list
4. Return dummy.next

## Time Complexity
O(n + m) - traverse both lists

## Space Complexity
O(1) - reuse existing nodes
