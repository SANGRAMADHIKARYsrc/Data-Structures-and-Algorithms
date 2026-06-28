# Lowest Common Ancestor of a BST - Notes

## Key Observations
- BST property enables O(h) solution
- LCA is where p and q split into different subtrees
- One of p or q could BE the LCA

## Alternative Approach
Recursive: same logic but with recursion. Generic LCA (without BST property) needs different approach.

## Interview Tips
- Iterative is preferred (O(1) space)
- Contrast with generic binary tree LCA (harder)

## Common Mistakes
- Not using BST property (treating as generic binary tree)
- Not handling case where p or q equals root
