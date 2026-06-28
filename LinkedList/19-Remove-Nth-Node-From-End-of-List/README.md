# Remove Nth Node From End of List

## Problem Link
[https://leetcode.com/problems/remove-nth-node-from-end-of-list/](https://leetcode.com/problems/remove-nth-node-from-end-of-list/)

## Difficulty
Medium

## Approach
Two pointers with offset n+1. When first reaches end, second is right before the node to remove.

## Algorithm
1. Dummy node before head
2. First pointer: advance n+1 steps from dummy
3. Move both pointers until first reaches null
4. Second.next = second.next.next (skip target node)
5. Return dummy.next

## Time Complexity
O(L) - single pass, L = list length

## Space Complexity
O(1) - two pointers
