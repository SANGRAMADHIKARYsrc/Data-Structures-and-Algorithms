# Best Time to Buy and Sell Stock - Notes

## Key Observations
- Must buy before selling
- Sliding window concept: expand right, track minimum on left
- Only one transaction allowed

## Alternative Approach
Brute force: check all pairs O(n^2)

## Interview Tips
- This is a sliding window problem in disguise
- Mention Kadane's algorithm connection for follow-ups

## Common Mistakes
- Selling before buying
- Not handling decreasing price array (profit = 0)
