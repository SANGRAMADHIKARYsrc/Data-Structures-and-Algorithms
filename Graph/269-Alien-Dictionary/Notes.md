# Alien Dictionary - Notes

## Key Observations
- Words are sorted in alien order, NOT characters within a word
- Only first differing character between adjacent words gives info
- Must detect invalid input (prefix case, cycles)

## Alternative Approach
DFS-based topological sort with cycle detection.

## Interview Tips
- Edge case: 'abc' before 'ab' is invalid
- Multiple valid orderings may exist

## Common Mistakes
- Thinking characters within a word are ordered
- Not handling prefix edge case
- Not detecting cycles (return empty string)
