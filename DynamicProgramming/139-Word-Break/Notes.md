# Word Break - Notes

## Key Observations
- dp[i] means s[0..i-1] can be segmented using dictionary words
- Break early once dp[i] is set to true
- HashSet for O(1) dictionary lookups

## Alternative Approach
Top-down recursion with memoization. BFS/DFS approaches.

## Interview Tips
- Convert list to HashSet for O(1) contains
- Similar to Coin Change but with strings

## Common Mistakes
- Not breaking early when dp[i] is found true
- Using list.contains() instead of HashSet (O(n) vs O(1))
