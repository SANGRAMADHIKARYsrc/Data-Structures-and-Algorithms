# ðŸ’¡ Interview Tips

## General Strategy

1. **Clarify the problem** â€” Ask about edge cases, constraints, input size
2. **Think out loud** â€” Share your thought process
3. **Start with brute force** â€” Then optimize
4. **Write clean code** â€” Use meaningful variable names
5. **Test your solution** â€” Walk through examples

## Common Patterns to Recognize

| Pattern | When to Use | Examples |
|---------|-------------|---------|
| Two Pointers | Sorted array, finding pairs | Two Sum (sorted), 3Sum |
| Sliding Window | Contiguous subarray/substring | Max subarray, min window |
| Binary Search | Sorted data, min/max optimization | Rotated array search |
| BFS | Shortest path, level-by-level | Tree level order |
| DFS | Exhaustive search, tree traversal | Path sum, word search |
| Dynamic Programming | Optimal substructure, overlapping subproblems | Coin change, LIS |
| Greedy | Local optimal = global optimal | Jump game, intervals |
| Backtracking | All combinations/permutations | Combination sum |
| Union Find | Connected components, cycle detection | Graph valid tree |
| Topological Sort | Dependency ordering | Course schedule |
| Monotonic Stack | Next greater/smaller element | Next greater element |

## Time Complexity Estimation

| Input Size | Expected Complexity |
|-----------|-------------------|
| n â‰¤ 10 | O(n!) or O(2â¿) |
| n â‰¤ 20 | O(2â¿) |
| n â‰¤ 100 | O(nÂ³) |
| n â‰¤ 1000 | O(nÂ²) |
| n â‰¤ 10â¶ | O(n log n) |
| n â‰¤ 10â¸ | O(n) |
| n > 10â¸ | O(log n) or O(1) |

## Edge Cases Checklist

- Empty input
- Single element
- Two elements
- All same elements
- Sorted / reverse sorted
- Negative numbers
- Integer overflow
- Null / None values
