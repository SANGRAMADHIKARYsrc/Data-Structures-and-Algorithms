# Graph Valid Tree - Notes

## Key Observations
- Tree = connected + acyclic
- n nodes with n-1 edges + connected = tree (no need for separate cycle check)
- Quick check: edges.length must be n-1

## Alternative Approach
Union-Find: union each edge, if union fails (same component) then cycle. DFS with parent tracking.

## Interview Tips
- Edge count check is a quick optimization
- Union-Find is elegant for this problem

## Common Mistakes
- Not checking edge count first
- Detecting cycle in undirected graph: must track parent to avoid false positive
