# Reorder List - Notes

## Key Observations
- Combines three fundamental linked list operations
- Must disconnect first half from second before reversing
- Interleave merge: first -> second -> first -> second

## Alternative Approach
Store in array, rearrange with two pointers. Uses O(n) space.

## Interview Tips
- Three classic linked list operations in one problem
- Practice each operation independently first

## Common Mistakes
- Not disconnecting halves (slow.next = null)
- Incorrect merge interleaving
