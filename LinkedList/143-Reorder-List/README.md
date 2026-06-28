# Reorder List

## Problem Link
[https://leetcode.com/problems/reorder-list/](https://leetcode.com/problems/reorder-list/)

## Difficulty
Medium

## Approach
Three steps: find middle (slow/fast), reverse second half, merge alternating from both halves.

## Algorithm
1. Find middle using slow/fast pointers
2. Reverse second half of list
3. Merge: alternate nodes from first and reversed second half

## Time Complexity
O(n) - three passes

## Space Complexity
O(1) - in-place
