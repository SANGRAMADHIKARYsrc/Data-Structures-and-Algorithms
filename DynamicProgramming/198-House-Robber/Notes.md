# House Robber - Notes

## Key Observations
- Can't rob adjacent houses
- At each house: rob it (prev2 + num) or skip it (prev1)
- Only need last two computed values

## Alternative Approach
Top-down recursion with memo. Full dp array instead of two variables.

## Interview Tips
- Classic DP with optimal substructure
- Foundation for House Robber II

## Common Mistakes
- Not handling single house case
- Confusing which prev value to add current house to
