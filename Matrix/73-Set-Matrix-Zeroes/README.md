# Set Matrix Zeroes

## Problem Link
[https://leetcode.com/problems/set-matrix-zeroes/](https://leetcode.com/problems/set-matrix-zeroes/)

## Difficulty
Medium

## Approach
Use first row and first column as markers. Track if first row/col themselves need zeroing with separate flags.

## Algorithm
1. Check if first row/col contain zeros (save in flags)
2. For each cell (i>0, j>0): if zero, mark matrix[i][0] and matrix[0][j] as 0
3. Use markers to zero out rows and columns
4. Finally zero first row/col if needed using saved flags

## Time Complexity
O(m * n) - three passes

## Space Complexity
O(1) - use matrix itself as storage
