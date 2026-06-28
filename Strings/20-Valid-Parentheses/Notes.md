# Valid Parentheses - Notes

## Key Observations
- Stack naturally handles nested brackets
- Must check stack is empty at end (unmatched openers)
- Must check stack not empty before pop (unmatched closers)

## Alternative Approach
Replace pairs iteratively (very slow). Counter approach only works for single bracket type.

## Interview Tips
- Classic stack problem, must know well
- Can also push expected closing bracket instead of opening

## Common Mistakes
- Not checking stack empty at end
- Not checking stack empty before pop
- Wrong bracket matching
