# Two Sum

## Problem Link
[https://leetcode.com/problems/two-sum/](https://leetcode.com/problems/two-sum/)

## Difficulty
Easy

## Approach
Use a HashMap to store each number's index. For each element, check if (target - current) exists in the map.

## Algorithm
1. Create HashMap<Integer, Integer>
2. Iterate through array
3. Compute difference = target - nums[i]
4. If difference exists in map, return [map.get(diff), i]
5. Otherwise, add nums[i] -> i to map

## Time Complexity
O(n) - single pass through array

## Space Complexity
O(n) - HashMap storage
