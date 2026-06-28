# Merge Two Sorted Lists - Notes

## Key Observations
- Dummy node simplifies edge cases (no special head handling)
- Only rearranges pointers, no new nodes created
- Remaining list is already sorted, just append

## Alternative Approach
Recursive: smaller head points to merge of remaining.

## Interview Tips
- Dummy node pattern is essential for linked list problems
- Building block for Merge K Sorted Lists

## Common Mistakes
- Not using dummy node (complex head handling)
- Forgetting to append remaining list
