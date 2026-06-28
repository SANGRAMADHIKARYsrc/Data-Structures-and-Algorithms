# Course Schedule - Notes

## Key Observations
- Three states distinguish between: not seen, in current path, fully processed
- Cycle = revisiting a node that's currently being processed
- Topological sort variant

## Alternative Approach
Kahn's algorithm (BFS): count in-degrees, process nodes with in-degree 0.

## Interview Tips
- Three-state DFS is standard for cycle detection in directed graphs
- BFS (Kahn's) is easier to implement for some

## Common Mistakes
- Using only 2 states (can't distinguish cycle from cross-edge)
- Not building adjacency list correctly
