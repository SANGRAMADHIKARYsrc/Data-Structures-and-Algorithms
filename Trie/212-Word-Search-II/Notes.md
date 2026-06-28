# Word Search II - Notes

## Key Observations
- Store words in trie (NOT the grid)
- Trie enables simultaneous search for all words
- Set word to null after finding to prevent duplicates
- Prune: stop DFS if current path not in trie

## Alternative Approach
Word Search I for each word (much slower without trie pruning).

## Interview Tips
- Key insight: trie stores dictionary, not grid
- Optimization: prune trie branches after finding all words on that branch

## Common Mistakes
- Building trie from grid instead of dictionary
- Not preventing duplicate results
- Not pruning early using trie
