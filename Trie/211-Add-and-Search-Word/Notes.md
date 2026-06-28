# Add and Search Word - Notes

## Key Observations
- '.' is wildcard matching any single character
- Recursion needed for wildcard: branch to all children
- Without wildcards, same as standard trie search

## Alternative Approach
HashMap with word length buckets + character matching.

## Interview Tips
- Wildcard search is a backtracking problem within trie
- Worst case with all dots is exponential

## Common Mistakes
- Not handling '.' wildcard (treating as literal character)
- Not checking all children for wildcard (only checking first match)
