Errors in API details won't be counted, as they are not relevant to the core concepts.
Errors caused by misreading the problem statement won't be counted either, as they are not relevant to the core concepts.


max heap: new PriorityQueue(Comparator.reverseOrder());
add remove peek size
PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> count.get(a) - count.get(b));
for(int n: count.keySet()){
heap.add(n);
}


stringbuilder: new StringBuilder();
deleteCharAt, append, toString,length,charAt

stack
push + pop , empty , peek


Collections.reverse(currLayer);





