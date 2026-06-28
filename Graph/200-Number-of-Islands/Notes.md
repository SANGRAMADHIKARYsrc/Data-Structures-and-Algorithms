# Number of Islands - Notes

## Key Observations
- Mark visited by changing '1' to '0' (no extra space)
- Each DFS explores one complete island
- 4-directional connectivity (up, down, left, right)

## Alternative Approach
BFS with queue. Union-Find for each '1' cell.

## Interview Tips
- Modifying input grid saves space but mention the trade-off
- Follow-up: Number of Islands II (dynamic, use Union-Find)

## Common Mistakes
- Not marking cells as visited (infinite loop)
- Using 8-directional instead of 4-directional
- Checking char '1' vs int 1
