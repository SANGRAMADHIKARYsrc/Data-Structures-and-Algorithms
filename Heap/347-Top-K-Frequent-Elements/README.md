# Top K Frequent Elements

## Problem Link
[https://leetcode.com/problems/top-k-frequent-elements/](https://leetcode.com/problems/top-k-frequent-elements/)

## Difficulty
Medium

## Approach
Count frequencies with HashMap. Use min-heap of size k: if heap exceeds k, remove minimum. Final heap contains k most frequent.

## Algorithm
1. Count frequency of each element
2. Min-heap of size k (by frequency)
3. For each unique element:
   - Add to heap
   - If heap.size() > k: poll minimum
4. Remaining k elements are the answer

## Time Complexity
O(n log k) - n elements, heap ops O(log k)

## Space Complexity
O(n) - HashMap + O(k) heap
