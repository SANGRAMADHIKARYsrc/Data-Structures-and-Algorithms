# Sum of Two Integers - Notes

## Key Observations
- XOR gives sum without carry
- AND gives carry bits
- Left shift carry by 1 for next position
- Repeat until no more carry

## Alternative Approach
Recursive approach: return getSum(a ^ b, (a & b) << 1)

## Interview Tips
- Understand bitwise operations thoroughly
- This simulates how hardware adders work

## Common Mistakes
- Forgetting to shift carry left
- Infinite loop if not handling negative numbers (Java handles this with 32-bit int)
