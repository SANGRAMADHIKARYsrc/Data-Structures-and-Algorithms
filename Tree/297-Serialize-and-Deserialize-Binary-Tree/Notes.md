# Serialize and Deserialize Binary Tree - Notes

## Key Observations
- BFS serialization: non-null nodes' children are next two entries
- Include null children for correct structure
- Deserialization mirrors serialization order

## Alternative Approach
DFS (preorder): serialize with preorder, deserialize recursively.

## Interview Tips
- BFS is more intuitive for serialization
- DFS preorder also works well

## Common Mistakes
- Not handling null nodes in serialization
- Off-by-one in deserialization index
