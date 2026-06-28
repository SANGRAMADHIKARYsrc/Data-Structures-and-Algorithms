# Longest Substring Without Repeating Characters - Notes

## Key Observations
- Sliding window with variable size
- Set tracks characters in current window
- Left pointer only moves right (never backwards)

## Alternative Approach
HashMap to store last index of each char, jump left pointer directly.

## Interview Tips
- Classic sliding window problem
- HashMap version is slightly more efficient (avoids inner while loop)

## Common Mistakes
- Not removing characters from set when shrinking window
- Off-by-one in window size calculation
