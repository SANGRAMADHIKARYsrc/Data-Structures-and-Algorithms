# Missing Number - Notes

## Key Observations
- Gauss formula: sum of 0..n = n*(n+1)/2
- XOR approach: XOR all indices with all values, result is missing number

## Alternative Approach
XOR approach: XOR n with each index and value. Sort then linear scan O(n log n). HashSet O(n) space.

## Interview Tips
- Sum approach risks integer overflow for very large n
- XOR approach avoids overflow

## Common Mistakes
- Integer overflow with large n in sum approach
- Forgetting n itself should be in the range
