# Palindromic Substrings - Notes

## Key Observations
- Each expansion step that matches IS a palindrome
- Same pattern as longest palindromic substring
- Manacher's algorithm can do this in O(n)

## Alternative Approach
DP table O(n^2) space. Manacher's O(n) time.

## Interview Tips
- Same expand-from-center technique
- Each expansion = one palindromic substring

## Common Mistakes
- Same as longest palindromic: forgetting even-length
- Not counting each expansion step
