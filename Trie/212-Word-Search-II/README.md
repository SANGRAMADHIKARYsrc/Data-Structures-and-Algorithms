# Word Search II

## Problem Link
[https://leetcode.com/problems/word-search-ii/](https://leetcode.com/problems/word-search-ii/)

## Difficulty
Hard

## Approach
Build trie from dictionary words. DFS on each cell, using trie to prune search. Mark found words to avoid duplicates.

## Algorithm
1. Build trie from all words
2. For each cell, DFS with trie navigation:
   - If char exists as child in trie, continue
   - If node has word, add to result and set to null (avoid duplicates)
   - Mark cell visited, recurse 4 directions, restore
3. Return result

## Time Complexity
O(m * n * 4^L) - L = max word length

## Space Complexity
O(W * L) - trie storage, W = num words
