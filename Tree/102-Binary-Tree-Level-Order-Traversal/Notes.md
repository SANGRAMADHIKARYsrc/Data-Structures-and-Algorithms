# Binary Tree Level Order Traversal - Notes

## Key Observations
- Queue.size() at start of each iteration gives level size
- Children added during processing belong to NEXT level
- BFS naturally processes level by level

## Alternative Approach
DFS with depth parameter, add to appropriate level list.

## Interview Tips
- queue.size() trick is essential for level-based BFS
- Foundation for zigzag, right side view, etc.

## Common Mistakes
- Not capturing queue size before processing (size changes as you add children)
- Adding null children to queue
