# Linked List Cycle

## Problem Link
[https://leetcode.com/problems/linked-list-cycle/](https://leetcode.com/problems/linked-list-cycle/)

## Difficulty
Easy

## Approach
Floyd's cycle detection: two pointers at different speeds. If they meet, cycle exists.

## Algorithm
1. slow = head, fast = head
2. While fast and fast.next exist:
   - slow moves 1 step
   - fast moves 2 steps
   - If slow == fast: cycle exists
3. Return false (no cycle)

## Time Complexity
O(n) - fast pointer traverses list

## Space Complexity
O(1) - two pointers
