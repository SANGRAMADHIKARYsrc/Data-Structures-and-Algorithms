# Subtree of Another Tree - Notes

## Key Observations
- Combines tree traversal with same-tree check
- Check at every node in s, not just matching roots
- Reuses Same Tree solution

## Alternative Approach
Merkle hashing: hash each subtree for O(1) comparison. String matching on serialized trees.

## Interview Tips
- Mention O(m+n) optimization with hashing
- This combines two fundamental tree operations

## Common Mistakes
- Only checking at root (must check every node)
- Not using exact same-tree comparison
