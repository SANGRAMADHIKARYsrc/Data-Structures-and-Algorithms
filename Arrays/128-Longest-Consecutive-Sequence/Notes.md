# Longest Consecutive Sequence - Notes

## Key Observations
- Only start counting from sequence START (num-1 not in set)
- This ensures each element is part of exactly one count
- HashSet gives O(1) contains check

## Alternative Approach
Sort array O(n log n) then scan for consecutive. Union-Find approach also works.

## Interview Tips
- The key insight is identifying sequence starts
- Without the num-1 check, it becomes O(n^2)

## Common Mistakes
- Not checking if num is start of sequence (leads to O(n^2))
- Not handling empty array
