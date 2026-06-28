# Valid Parentheses

## Problem Link
[https://leetcode.com/problems/valid-parentheses/](https://leetcode.com/problems/valid-parentheses/)

## Difficulty
Easy

## Approach
Stack: push opening brackets, pop and match for closing brackets. Valid if stack is empty at end.

## Algorithm
1. For each char:
   - If opening bracket: push to stack
   - If closing bracket:
     - If stack empty: return false
     - Pop and check if it matches
2. Return stack.isEmpty()

## Time Complexity
O(n) - single pass

## Space Complexity
O(n) - stack
