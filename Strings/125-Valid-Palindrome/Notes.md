# Valid Palindrome - Notes

## Key Observations
- Only consider alphanumeric characters
- Case-insensitive comparison
- Character.isLetterOrDigit() and Character.toLowerCase() are key

## Alternative Approach
Filter string first, then compare with reverse. Uses O(n) space.

## Interview Tips
- In-place two pointers is more efficient
- Clarify: what counts as alphanumeric?

## Common Mistakes
- Not skipping non-alphanumeric characters
- Case-sensitive comparison
