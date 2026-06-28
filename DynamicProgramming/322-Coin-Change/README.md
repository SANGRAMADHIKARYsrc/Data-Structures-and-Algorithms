# Coin Change

## Problem Link
[https://leetcode.com/problems/coin-change/](https://leetcode.com/problems/coin-change/)

## Difficulty
Medium

## Approach
Bottom-up DP: compute minimum coins for each amount from 1 to target. For each amount, try each coin denomination.

## Algorithm
1. dp[0] = 0, dp[1..amount] = amount+1 (sentinel)
2. For each amount i from 1 to target:
   - For each coin:
     - If coin <= i: dp[i] = min(dp[i], dp[i-coin] + 1)
3. Return dp[amount] if <= amount, else -1

## Time Complexity
O(amount * coins) - nested iteration

## Space Complexity
O(amount) - dp array
