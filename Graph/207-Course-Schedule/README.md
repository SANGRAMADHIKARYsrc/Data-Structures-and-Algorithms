# Course Schedule

## Problem Link
[https://leetcode.com/problems/course-schedule/](https://leetcode.com/problems/course-schedule/)

## Difficulty
Medium

## Approach
DFS cycle detection: build adjacency list, use 3 states (unvisited, visiting, visited). Cycle exists if we revisit a node in current DFS path.

## Algorithm
1. Build adjacency list from prerequisites
2. State array: 0=unvisited, 1=visiting, 2=visited
3. For each course, run DFS:
   - If state is 'visiting': cycle found
   - If state is 'visited': no cycle from here
   - Mark as 'visiting', DFS on neighbors
   - Mark as 'visited' when done
4. Return true if no cycles

## Time Complexity
O(V + E) - visit each node and edge once

## Space Complexity
O(V + E) - adjacency list + state array
