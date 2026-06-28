# Merge K Sorted Lists

## Problem Link
[https://leetcode.com/problems/merge-k-sorted-lists/](https://leetcode.com/problems/merge-k-sorted-lists/)

## Difficulty
Hard

## Approach
Min-heap of size k: always extract minimum from frontier of k lists. Push next element from that list.

## Algorithm
1. Add head of each non-empty list to min-heap
2. While heap not empty:
   - Poll minimum node
   - Add to result
   - If node.next exists, push to heap
3. Return dummy.next

## Time Complexity
O(N log k) - N total nodes, k lists, each heap op is O(log k)

## Space Complexity
O(k) - heap size
