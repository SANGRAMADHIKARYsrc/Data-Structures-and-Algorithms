# Best Time to Buy and Sell Stock

## Problem Link
[https://leetcode.com/problems/best-time-to-buy-and-sell-stock/](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)

## Difficulty
Easy

## Approach
Find local minimum and search for local maximum after it. Track minimum price seen so far and maximum profit possible.

## Algorithm
1. Initialize minPrice = MAX_VALUE, maxProfit = 0
2. For each price:
   - If price < minPrice, update minPrice
   - Else update maxProfit = max(maxProfit, price - minPrice)
3. Return maxProfit

## Time Complexity
O(n) - single pass

## Space Complexity
O(1) - constant space
