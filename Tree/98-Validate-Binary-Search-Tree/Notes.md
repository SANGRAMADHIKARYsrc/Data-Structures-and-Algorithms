# Validate Binary Search Tree - Notes

## Key Observations
- Use long to handle Integer.MIN_VALUE edge case
- BST property: all left descendants < node < all right descendants
- Not just immediate children, but entire subtrees

## Alternative Approach
In-order traversal: values must be strictly increasing.

## Interview Tips
- Use Long.MIN_VALUE/MAX_VALUE, not Integer (edge case)
- In-order traversal approach is equally valid

## Common Mistakes
- Only checking immediate children (not entire subtree range)
- Using int instead of long for bounds
