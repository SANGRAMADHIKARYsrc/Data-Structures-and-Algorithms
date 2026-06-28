# Jump Game - Notes

## Key Observations
- Work backwards: if position can reach goal, it becomes new goal
- Greedy: leftmost position that can reach current goal
- No need for DP array

## Alternative Approach
Forward greedy: track maximum reachable index. DP: cache each position as good/bad. Recursive DFS.

## Interview Tips
- Greedy is O(1) space, DP is O(n) space
- Mention the progression: recursion -> memo -> DP -> greedy

## Common Mistakes
- Iterating forward when backward is simpler
- Using full DP when greedy suffices
