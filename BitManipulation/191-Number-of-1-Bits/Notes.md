# Number of 1 Bits - Notes

## Key Observations
- Use unsigned right shift (>>>) to handle negative numbers
- n AND 1 extracts the least significant bit
- Alternative: n = n AND (n-1) removes last set bit

## Alternative Approach
Brian Kernighan's: n &= (n-1) removes lowest set bit, count iterations.

## Interview Tips
- Use >>> not >> in Java for unsigned shift
- Brian Kernighan's trick is O(number of 1 bits)

## Common Mistakes
- Using >> instead of >>> (sign extension for negative numbers)
- Using modulo instead of bitwise AND (slower)
