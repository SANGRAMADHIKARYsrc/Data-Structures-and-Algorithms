# Encode and Decode Strings - Notes

## Key Observations
- Length prefix makes any delimiter safe (handles '#' in strings)
- No ambiguity: length tells exactly how many chars to read
- Works for any character set including '#' and digits

## Alternative Approach
Escaping special characters. Using non-ASCII delimiter.

## Interview Tips
- Length-prefixed encoding is robust and unambiguous
- Common in network protocols

## Common Mistakes
- Using simple delimiter without length prefix (breaks if delimiter appears in string)
- Not handling empty strings
