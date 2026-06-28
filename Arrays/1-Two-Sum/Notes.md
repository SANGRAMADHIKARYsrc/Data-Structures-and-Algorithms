# Two Sum - Notes

## Key Observations
- Map stores index of last occurrence of each number
- Don't use same element twice
- HashMap gives O(1) lookup for complement

## Alternative Approach
Brute force: nested loops O(n^2). Sort + two pointers O(n log n) but loses original indices.

## Interview Tips
- Clarify: can there be duplicate numbers? Can we use the same element twice?
- HashMap approach is the expected optimal solution

## Common Mistakes
- Using same element twice
- Not handling case where complement equals current number
