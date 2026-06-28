# Add and Search Word

## Problem Link
[https://leetcode.com/problems/add-and-search-word-data-structure-design/](https://leetcode.com/problems/add-and-search-word-data-structure-design/)

## Difficulty
Medium

## Approach
Trie with wildcard: addWord is standard trie insert. Search handles '.' by branching to all children.

## Algorithm
1. addWord: standard trie insertion
2. search: recursive helper
   - If '.' encountered: try all non-null children
   - If regular char: follow that child
   - If end of word: check isEnd

## Time Complexity
O(m) for addWord, O(26^m) worst case for search with all dots

## Space Complexity
O(n * m) - trie storage
