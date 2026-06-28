# Valid Anagram - Notes

## Key Observations
- Anagram: same chars, same frequencies, different order
- 26-char array is more efficient than HashMap for lowercase letters
- Can combine increment and decrement in one loop

## Alternative Approach
Sort both strings and compare O(n log n). HashMap for Unicode support.

## Interview Tips
- Follow-up: what if input contains Unicode? Use HashMap instead.

## Common Mistakes
- Not checking length equality first
- Using HashMap when array suffices for lowercase letters
