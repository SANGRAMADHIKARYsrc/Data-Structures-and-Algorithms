# Maximum Product Subarray - Notes

## Key Observations
- Negative * negative = positive, so track min product too
- A zero resets both max and min
- Must track both curMax and curMin due to sign changes

## Alternative Approach
Brute force O(n^2) checking all subarrays.

## Interview Tips
- Key insight: negative numbers can flip min to max
- Always track both extremes

## Common Mistakes
- Only tracking max product, forgetting min
- Not saving temp before updating curMax
