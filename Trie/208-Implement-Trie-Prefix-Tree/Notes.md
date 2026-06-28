# Implement Trie Prefix Tree - Notes

## Key Observations
- Node doesn't store its own character (determined by parent's children index)
- Root node has no character
- isEnd distinguishes complete words from prefixes

## Alternative Approach
HashMap-based children instead of array. Compressed trie (radix tree).

## Interview Tips
- Array children vs HashMap: array is faster for known charset
- Foundation for Add/Search Word and Word Search II

## Common Mistakes
- Storing character in node (unnecessary, position determines char)
- Forgetting isEnd flag (can't distinguish 'app' from 'apple' prefix)
