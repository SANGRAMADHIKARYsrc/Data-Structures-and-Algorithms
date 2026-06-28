# Binary Tree Maximum Path Sum - Notes

## Key Observations
- Helper returns max path WITHOUT split (can only go up to parent)
- Global max tracks best path WITH split (through a node)
- Negative branches are ignored (max with 0)

## Alternative Approach
No significantly different approach; this is the standard solution.

## Interview Tips
- Key distinction: return value vs global update
- Ignoring negative branches with max(0, ...) is crucial

## Common Mistakes
- Returning path with split (can't extend further up)
- Not handling negative values correctly
