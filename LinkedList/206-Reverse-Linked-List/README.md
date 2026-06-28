# Reverse Linked List

## Problem Link
[https://leetcode.com/problems/reverse-linked-list/](https://leetcode.com/problems/reverse-linked-list/)

## Difficulty
Easy

## Approach
Iterative: maintain prev and curr pointers, reverse each link as you traverse.

## Algorithm
1. prev = null, curr = head
2. While curr != null:
   - Save next = curr.next
   - Reverse: curr.next = prev
   - Move: prev = curr, curr = next
3. Return prev (new head)

## Time Complexity
O(n) - single pass

## Space Complexity
O(1) - constant space
