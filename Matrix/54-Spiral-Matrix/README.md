# Spiral Matrix

## Problem Link
[https://leetcode.com/problems/spiral-matrix/](https://leetcode.com/problems/spiral-matrix/)

## Difficulty
Medium

## Approach
Track four boundaries (top, bottom, left, right). Traverse each edge of the spiral, shrinking boundaries after each pass.

## Algorithm
1. Initialize boundaries: top=0, bottom=m-1, left=0, right=n-1
2. While boundaries valid:
   - Traverse right along top row, top++
   - Traverse down along right col, right--
   - If top <= bottom: traverse left along bottom row, bottom--
   - If left <= right: traverse up along left col, left++
3. Return result

## Time Complexity
O(m * n) - visit each cell once

## Space Complexity
O(1) - excluding output
