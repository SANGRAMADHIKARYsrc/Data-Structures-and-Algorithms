# Remove Nth Node From End of List - Notes

## Key Observations
- Offset of n+1 means second stops at node BEFORE target
- Dummy node handles edge case of removing head
- Single pass solution

## Alternative Approach
Two passes: first to find length, second to remove. Stack-based approach.

## Interview Tips
- Dummy node is crucial for removing head node
- Clarify: is n always valid?

## Common Mistakes
- Off-by-one in pointer offset
- Not using dummy node (fails when removing head)
