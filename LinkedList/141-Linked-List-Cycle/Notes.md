# Linked List Cycle - Notes

## Key Observations
- Fast pointer moves 2x speed of slow
- If cycle exists, fast will eventually catch slow
- Floyd's tortoise and hare algorithm

## Alternative Approach
HashSet to store visited nodes O(n) space.

## Interview Tips
- Know Floyd's algorithm by name
- Follow-up: find cycle start (move one pointer to head, both move 1 step)

## Common Mistakes
- Not checking fast.next != null
- Comparing values instead of references
