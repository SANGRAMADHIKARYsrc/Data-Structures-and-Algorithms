# Top K Frequent Elements - Notes

## Key Observations
- Min-heap keeps k largest by removing smallest
- Alternative: bucket sort using frequency as index O(n)

## Alternative Approach
Bucket sort: index = frequency, O(n) time. QuickSelect: O(n) average.

## Interview Tips
- Min-heap of size k is a common pattern for 'top k'
- Bucket sort is O(n) but uses more space

## Common Mistakes
- Using max-heap (need to process all elements, then pop k times)
- Not maintaining heap size at k
