# Number of Connected Components in an Undirected Graph - Notes

## Key Observations
- Same pattern as Number of Islands but on a graph
- Each DFS call explores one connected component
- Adjacency list for undirected graph: add both directions

## Alternative Approach
BFS from each unvisited node. Union-Find: union each edge, count distinct parents.

## Interview Tips
- Union-Find is often preferred for dynamic connectivity
- BFS and DFS both work equally well here

## Common Mistakes
- Not adding both directions for undirected edges
- Not handling isolated nodes (no edges)
