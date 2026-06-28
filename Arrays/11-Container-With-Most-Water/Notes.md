# Container With Most Water - Notes

## Key Observations
- Width decreases as pointers move inward
- Moving shorter line might find taller line
- Moving taller line can never increase area (bounded by shorter)

## Alternative Approach
Brute force O(n^2) checking all pairs.

## Interview Tips
- Greedy: always move the shorter pointer
- Area is limited by the shorter height

## Common Mistakes
- Moving the taller pointer instead of shorter
- Off-by-one in width calculation
