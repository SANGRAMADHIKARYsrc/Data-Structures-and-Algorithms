# Meeting Rooms II

## Problem Link
[https://leetcode.com/problems/meeting-rooms-ii/](https://leetcode.com/problems/meeting-rooms-ii/)

## Difficulty
Medium

## Approach
Sort by start time. Use min-heap to track end times of active meetings. If earliest ending meeting ends before current starts, reuse that room.

## Algorithm
1. Sort intervals by start time
2. Min-heap stores end times of active meetings
3. For each meeting:
   - If heap not empty and earliest end <= current start: poll (room freed)
   - Add current end time to heap
4. Return heap size (number of rooms needed)

## Time Complexity
O(n log n) - sorting + heap operations

## Space Complexity
O(n) - heap storage
