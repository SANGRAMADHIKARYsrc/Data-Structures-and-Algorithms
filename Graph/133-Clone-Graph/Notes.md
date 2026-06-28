# Clone Graph - Notes

## Key Observations
- HashMap maps original node to its clone
- Handles cycles: check if already visited before recursing
- Deep copy: all nodes and edges must be new objects

## Alternative Approach
BFS with queue: clone level by level.

## Interview Tips
- Classic graph traversal with visited tracking
- Clarify: deep copy means no shared references

## Common Mistakes
- Not handling null input
- Infinite loop without visited check
- Shallow copy instead of deep copy
