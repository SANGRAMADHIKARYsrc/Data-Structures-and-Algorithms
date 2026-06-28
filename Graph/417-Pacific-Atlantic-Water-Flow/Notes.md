# Pacific Atlantic Water Flow - Notes

## Key Observations
- Reverse thinking: flow from ocean inward (uphill)
- Much more efficient than DFS from each cell
- Intersection of Pacific-reachable and Atlantic-reachable

## Alternative Approach
BFS from borders. Forward DFS from each cell (less efficient).

## Interview Tips
- Reverse flow is the key insight
- Common pattern: work backwards from goal

## Common Mistakes
- Forward DFS from each cell is O(m*n * m*n)
- Incorrect direction of flow comparison
