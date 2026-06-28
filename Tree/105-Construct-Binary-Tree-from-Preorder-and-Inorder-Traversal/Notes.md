# Construct Binary Tree from Preorder and Inorder Traversal - Notes

## Key Observations
- Preorder gives root order, inorder gives left/right split
- HashMap for O(1) inorder index lookup
- Must build left subtree before right (preorder sequence)

## Alternative Approach
Iterative approach using stack.

## Interview Tips
- Classic recursion problem
- HashMap optimization is expected

## Common Mistakes
- Building right before left (breaks preorder index)
- Not using HashMap (O(n^2) with linear search)
