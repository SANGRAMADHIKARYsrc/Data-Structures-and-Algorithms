# Group Anagrams - Notes

## Key Observations
- Frequency count as key avoids sorting
- Arrays.toString() creates consistent string key
- computeIfAbsent simplifies map initialization

## Alternative Approach
Sort each string as key O(n * k log k). Tuple of counts as key.

## Interview Tips
- Count-based key is O(k) vs sort-based key O(k log k)
- Same pattern: find canonical form for each group

## Common Mistakes
- Using sorted string as key (works but slower)
- Not handling empty strings
