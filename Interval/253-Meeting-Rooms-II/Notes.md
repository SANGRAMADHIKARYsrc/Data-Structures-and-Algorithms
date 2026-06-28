# Meeting Rooms II - Notes

## Key Observations
- Min-heap tracks earliest ending meeting
- If a room is freed (meeting ended), reuse it
- Heap size at end = max concurrent meetings = rooms needed

## Alternative Approach
Separate start/end arrays, two pointers: count meetings in progress at each time point.

## Interview Tips
- Min-heap is natural for 'earliest end time' queries
- Alternative: chronological ordering of start/end events

## Common Mistakes
- Using max-heap instead of min-heap
- Not sorting by start time first
