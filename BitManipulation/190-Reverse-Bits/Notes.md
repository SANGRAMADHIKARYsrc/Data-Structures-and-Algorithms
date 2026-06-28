# Reverse Bits - Notes

## Key Observations
- Must process all 32 bits (not just until n becomes 0)
- Use unsigned right shift >>> for n
- Build result by shifting left and adding bits from n

## Alternative Approach
Divide and conquer: swap halves recursively (16, 8, 4, 2, 1 bit groups).

## Interview Tips
- Always process 32 bits, not just significant bits
- Follow-up: if called many times, use caching with byte lookup table

## Common Mistakes
- Stopping when n becomes 0 (need all 32 bits)
- Using >> instead of >>> for unsigned shift
