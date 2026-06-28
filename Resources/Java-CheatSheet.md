# â˜• Java Cheat Sheet for DSA

## Collections Framework

### ArrayList
```java
List<Integer> list = new ArrayList<>();
list.add(1);           // O(1) amortized
list.get(0);           // O(1)
list.set(0, 5);        // O(1)
list.remove(0);        // O(n)
list.size();           // O(1)
list.contains(5);      // O(n)
Collections.sort(list); // O(n log n)
```

### HashMap
```java
Map<String, Integer> map = new HashMap<>();
map.put("key", 1);            // O(1)
map.get("key");               // O(1)
map.containsKey("key");       // O(1)
map.containsValue(1);         // O(n)
map.remove("key");            // O(1)
map.getOrDefault("key", 0);   // O(1)
map.keySet();                 // O(1)
map.values();                 // O(1)
map.entrySet();               // O(1)
```

### HashSet
```java
Set<Integer> set = new HashSet<>();
set.add(1);          // O(1)
set.contains(1);     // O(1)
set.remove(1);       // O(1)
set.size();          // O(1)
```

### Stack
```java
Stack<Integer> stack = new Stack<>();
// Or use: Deque<Integer> stack = new ArrayDeque<>();
stack.push(1);       // O(1)
stack.pop();         // O(1)
stack.peek();        // O(1)
stack.isEmpty();     // O(1)
```

### Queue
```java
Queue<Integer> queue = new LinkedList<>();
queue.offer(1);      // O(1)
queue.poll();        // O(1)
queue.peek();        // O(1)
queue.isEmpty();     // O(1)
```

### PriorityQueue (Min-Heap)
```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
minHeap.offer(1);    // O(log n)
minHeap.poll();      // O(log n)
minHeap.peek();      // O(1)
```

### LinkedList
```java
LinkedList<Integer> ll = new LinkedList<>();
ll.addFirst(1);      // O(1)
ll.addLast(2);       // O(1)
ll.removeFirst();    // O(1)
ll.removeLast();     // O(1)
```

## Arrays
```java
int[] arr = new int[n];
Arrays.sort(arr);                    // O(n log n)
Arrays.fill(arr, 0);                // O(n)
int[] copy = Arrays.copyOf(arr, n); // O(n)
Arrays.binarySearch(arr, key);      // O(log n), array must be sorted
```

## String Operations
```java
String s = "hello";
s.charAt(0);             // O(1)
s.substring(1, 3);       // O(n)
s.length();              // O(1)
s.toCharArray();         // O(n)
s.toLowerCase();         // O(n)
s.toUpperCase();         // O(n)
Character.isLetterOrDigit(c); // O(1)
Character.toLowerCase(c);     // O(1)

StringBuilder sb = new StringBuilder();
sb.append("hello");      // O(1) amortized
sb.toString();           // O(n)
sb.reverse();            // O(n)
```

## Common Patterns
```java
// Swap
int temp = a; a = b; b = temp;

// Integer limits
Integer.MAX_VALUE;  // 2147483647
Integer.MIN_VALUE;  // -2147483648

// Math
Math.max(a, b);
Math.min(a, b);
Math.abs(a);
```
