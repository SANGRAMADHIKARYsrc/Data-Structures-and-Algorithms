# Product of Array Except Self

## Problem Link
[https://leetcode.com/problems/product-of-array-except-self/](https://leetcode.com/problems/product-of-array-except-self/)

## Difficulty
Medium

## Approach
Two passes: first pass computes prefix products (left to right), second pass multiplies by suffix products (right to left).

## Algorithm
1. Create result array, result[0] = 1
2. Forward pass: result[i] = result[i-1] * nums[i-1] (prefix product)
3. Backward pass with running right product:
   - result[i] *= right
   - right *= nums[i]
4. Return result

## Time Complexity
O(n) - two passes

## Space Complexity
O(1) - output array not counted as extra space
