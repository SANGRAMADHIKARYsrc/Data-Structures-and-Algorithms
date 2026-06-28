# House Robber II - Notes

## Key Observations
- Circular arrangement means first and last are adjacent
- Can't rob both first and last
- Reduce to two linear House Robber problems

## Alternative Approach
DP with extra state tracking if first house was robbed.

## Interview Tips
- Reduction to simpler problem is elegant
- Mention the circular constraint explicitly

## Common Mistakes
- Not handling single house edge case
- Including both first and last in same subproblem
