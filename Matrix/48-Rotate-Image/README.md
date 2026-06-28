# Rotate Image

## Problem Link
[https://leetcode.com/problems/rotate-image/](https://leetcode.com/problems/rotate-image/)

## Difficulty
Medium

## Approach
Rotate layer by layer. For each layer, rotate four elements at a time in reverse order using a temp variable.

## Algorithm
1. For each layer (i from 0 to n/2):
   - For each position j in layer:
     - Save top-left in temp
     - top-left = bottom-left
     - bottom-left = bottom-right
     - bottom-right = top-right
     - top-right = temp

## Time Complexity
O(n^2) - touch each cell once

## Space Complexity
O(1) - in-place rotation
