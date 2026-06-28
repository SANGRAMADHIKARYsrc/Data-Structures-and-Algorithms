# Longest Palindromic Substring - Notes

## Key Observations
- Each char is potential center of palindrome
- Must check both odd (single center) and even (double center)
- Expand outward while chars match

## Alternative Approach
DP: dp[i][j] = true if s[i..j] is palindrome O(n^2) space. Manacher's algorithm O(n).

## Interview Tips
- Expand from center is most intuitive
- Mention Manacher's for O(n) bonus points

## Common Mistakes
- Forgetting even-length palindromes
- Wrong index calculation for start position
