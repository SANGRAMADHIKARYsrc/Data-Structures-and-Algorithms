# Set Matrix Zeroes - Notes

## Key Observations
- First row and column serve as storage for which rows/cols to zero
- Must handle first row/col separately to avoid overwriting markers
- Process first row/col flags LAST

## Alternative Approach
Use separate sets for zero rows/cols O(m+n) space. Brute force copy matrix O(m*n) space.

## Interview Tips
- O(1) space is the key differentiator
- Order matters: process markers before first row/col

## Common Mistakes
- Zeroing first row/col before using them as markers
- Not handling first row/col separately
