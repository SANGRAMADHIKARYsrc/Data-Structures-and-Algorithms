# Product of Array Except Self - Notes

## Key Observations
- Cannot use division (constraint)
- Prefix product from left, suffix product from right
- Result array itself stores prefix, then multiplied by suffix in-place

## Alternative Approach
Division approach: compute total product, divide by each element. Fails with zeros.

## Interview Tips
- Interviewer expects O(n) without division
- Mention the constraint about not using division

## Common Mistakes
- Off-by-one in prefix computation
- Forgetting to handle zeros if division approach used
