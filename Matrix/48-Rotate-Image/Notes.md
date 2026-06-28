# Rotate Image - Notes

## Key Observations
- Square matrix enables in-place rotation
- Four-way swap: temp = a, a = d, d = c, c = b, b = temp
- Process n/2 layers, each layer has (n-1-2*layer) elements

## Alternative Approach
Transpose + reverse each row. Simpler to implement.

## Interview Tips
- Transpose + reverse is easier to remember and explain
- Layer-by-layer shows deeper understanding

## Common Mistakes
- Wrong index mapping for the four positions
- Off-by-one in layer boundaries
