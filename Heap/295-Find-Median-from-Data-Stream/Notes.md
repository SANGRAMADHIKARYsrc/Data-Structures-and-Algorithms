# Find Median from Data Stream - Notes

## Key Observations
- maxHeap.top <= median <= minHeap.top
- Balance: maxHeap can have at most 1 more element
- All elements in maxHeap <= all elements in minHeap

## Alternative Approach
Sorted list with binary search insert O(n). Self-balancing BST.

## Interview Tips
- Two-heap pattern is the standard approach
- Ensure balance after every insertion

## Common Mistakes
- Not maintaining balance between heaps
- Using wrong heap type (max vs min)
- Integer overflow in average calculation (use 2.0)
