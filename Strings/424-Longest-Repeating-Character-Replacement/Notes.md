# Longest Repeating Character Replacement - Notes

## Key Observations
- Limited to chars A-Z (26 chars)
- Window is valid when: size - maxFrequency <= k
- maxCount doesn't need to decrease (window only grows)

## Alternative Approach
For each of 26 chars, binary search for longest valid window.

## Interview Tips
- Key insight: we need to replace (windowSize - maxCount) chars
- maxCount optimization: it never needs to decrease

## Common Mistakes
- Not limiting to uppercase A-Z
- Decreasing maxCount when shrinking (not necessary)
