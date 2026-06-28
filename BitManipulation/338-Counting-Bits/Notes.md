# Counting Bits - Notes

## Key Observations
- Pattern repeats with each power of 2
- result[i] = result[i - highestPowerOf2LessThanI] + 1
- Write out results for 0-16 to see the pattern

## Alternative Approach
For each number, count bits individually O(n log n). Or use i >> 1 relationship.

## Interview Tips
- Look for DP pattern by writing out small examples
- Alternative: result[i] = result[i >> 1] + (i & 1)

## Common Mistakes
- Not updating offset at correct power of 2
- Off-by-one in offset calculation
