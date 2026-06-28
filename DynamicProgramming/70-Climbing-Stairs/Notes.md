# Climbing Stairs - Notes

## Key Observations
- Fibonacci sequence in disguise
- Subproblem: ways to reach step n from steps n-1 and n-2
- Bottom-up DP avoids recursion overhead

## Alternative Approach
Top-down recursion with memoization. Matrix exponentiation O(log n).

## Interview Tips
- Classic intro to DP
- Mention it's Fibonacci when explaining

## Common Mistakes
- Not handling base cases n=1 and n=2
- Using array when two variables suffice
