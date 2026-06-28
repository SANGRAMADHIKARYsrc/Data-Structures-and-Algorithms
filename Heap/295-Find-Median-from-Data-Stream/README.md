# Find Median from Data Stream

## Problem Link
[https://leetcode.com/problems/find-median-from-data-stream/](https://leetcode.com/problems/find-median-from-data-stream/)

## Difficulty
Hard

## Approach
Two heaps: maxHeap for lower half, minHeap for upper half. Median is either maxHeap top or average of both tops.

## Algorithm
1. maxHeap (lower half), minHeap (upper half)
2. addNum: add to maxHeap, move max to minHeap for balance
   - If minHeap larger, move min back to maxHeap
3. findMedian:
   - If sizes equal: average of both tops
   - If maxHeap larger: maxHeap top

## Time Complexity
O(log n) for addNum, O(1) for findMedian

## Space Complexity
O(n) - both heaps
