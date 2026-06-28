# 3Sum - Notes

## Key Observations
- Sorting enables two-pointer technique
- -a = b + c transformation
- Skip duplicates at both levels to avoid repeated triplets

## Alternative Approach
HashSet to store unique triplets O(n^2) but harder to avoid duplicates.

## Interview Tips
- Always sort first for two-pointer problems
- Duplicate skipping is the tricky part
- Follow-up: 4Sum uses same pattern with extra loop

## Common Mistakes
- Not skipping duplicates for first element
- Not skipping duplicates for inner pair after finding a match
