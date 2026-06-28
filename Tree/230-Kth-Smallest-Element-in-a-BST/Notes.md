# Kth Smallest Element in a BST - Notes

## Key Observations
- In-order traversal of BST = sorted order
- Iterative avoids processing all nodes (stop at k)
- Go left until null, pop, go right once

## Alternative Approach
Store in sorted array (full traversal). Augmented BST with subtree sizes for O(log n).

## Interview Tips
- Iterative in-order is the optimal approach
- Follow-up: if tree is modified often, augment with subtree counts

## Common Mistakes
- Full traversal when only k elements needed
- Using recursive in-order (harder to stop early)
