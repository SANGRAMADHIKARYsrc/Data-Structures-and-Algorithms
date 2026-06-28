# Coin Change - Notes

## Key Observations
- Bottom-up avoids recursion stack overflow
- amount+1 serves as infinity sentinel
- Each subproblem: min coins for smaller amounts

## Alternative Approach
Top-down DFS with memoization. BFS level-by-level (each level = one more coin).

## Interview Tips
- Classic unbounded knapsack variant
- Greedy (largest coin first) does NOT work for all cases

## Common Mistakes
- Using greedy approach (fails for certain coin sets)
- Not initializing dp with sentinel value
