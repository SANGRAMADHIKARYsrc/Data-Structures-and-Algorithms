# Reverse Linked List - Notes

## Key Observations
- Save next before reversing link
- prev starts as null (new tail)
- After loop, prev is the new head

## Alternative Approach
Recursive: reverse(head.next), then head.next.next = head, head.next = null.

## Interview Tips
- Must know both iterative and recursive
- Foundation for many linked list problems

## Common Mistakes
- Losing reference to next node
- Not returning prev (returning curr which is null)
