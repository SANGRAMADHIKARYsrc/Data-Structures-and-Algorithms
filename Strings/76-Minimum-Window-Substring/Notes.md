# Minimum Window Substring - Notes

## Key Observations
- 'have' counts unique chars with satisfied counts
- 'required' = number of unique chars in T
- Window is valid when have == required
- Use .intValue() for Integer comparison in Java

## Alternative Approach
Filtered s (only chars in t) for optimization when |t| << |s|.

## Interview Tips
- This is the hardest sliding window problem
- Integer comparison in Java: use .intValue() or .equals()

## Common Mistakes
- Using == instead of .equals() for Integer comparison
- Not handling duplicate chars in T correctly
