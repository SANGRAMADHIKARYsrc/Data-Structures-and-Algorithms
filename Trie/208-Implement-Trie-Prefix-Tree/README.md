# Implement Trie Prefix Tree

## Problem Link
[https://leetcode.com/problems/implement-trie-prefix-tree/](https://leetcode.com/problems/implement-trie-prefix-tree/)

## Difficulty
Medium

## Approach
TrieNode has 26 children (a-z) and isEnd flag. Insert traverses/creates nodes. Search/startsWith traverse and check.

## Algorithm
1. TrieNode: children[26] array + isEnd boolean
2. Insert: create nodes along path, mark last as end
3. Search: traverse path, return node.isEnd
4. StartsWith: traverse path, return node != null

## Time Complexity
O(m) per operation - m = word/prefix length

## Space Complexity
O(n * m) - n words, m avg length
