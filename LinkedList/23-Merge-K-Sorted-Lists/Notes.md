# Merge K Sorted Lists - Notes

## Key Observations
- Heap maintains frontier of k lists
- Always know the global minimum in O(log k)
- Divide and conquer alternative: merge pairs recursively

## Alternative Approach
Divide and conquer: merge lists in pairs, reducing k by half each round. Also O(N log k).

## Interview Tips
- Both heap and divide-and-conquer are O(N log k)
- Heap is more intuitive, D&C uses less space

## Common Mistakes
- Adding null nodes to heap
- Not handling empty lists array
