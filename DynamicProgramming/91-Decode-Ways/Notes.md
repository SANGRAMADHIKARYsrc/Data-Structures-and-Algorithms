# Decode Ways - Notes

## Key Observations
- '0' cannot be decoded alone, must be part of 10 or 20
- Edge cases: 10, 20 decoded one way; 11-19, 21-26 decoded two ways
- Similar to Climbing Stairs but with validity checks

## Alternative Approach
Top-down recursion with memoization.

## Interview Tips
- Many edge cases with zeros
- Walk through examples: '226', '10', '06'

## Common Mistakes
- Not handling '0' characters properly
- Forgetting that '06' is invalid (leading zero in two-digit)
