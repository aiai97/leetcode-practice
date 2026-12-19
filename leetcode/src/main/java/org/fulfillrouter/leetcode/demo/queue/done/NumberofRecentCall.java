package org.fulfillrouter.leetcode.demo.queue.done;

// easy -> no need to do it again

import java.util.LinkedList;
import java.util.Queue;

class RecentCounter {
    Queue<Integer> queue;

    public RecentCounter() {
        queue =  new LinkedList<>();
    }

    public int ping(int t) {
        queue.offer(t);
        while(!queue.isEmpty() && queue.peek() < t - 3000){
            queue.poll();
        }
        return queue.size();
    }
}

//class RecentCounter {
//    Queue<Integer> queue;
//    public RecentCounter() {
//        queue = new LinkedList<Integer>();
//    }
//
//    public int ping(int t) {
//        queue.offer(t);
//        while(!queue.isEmpty() && t - queue.peek() > 3000){ // do it many times
//            queue.poll();
//        }
//        return queue.size();
//    }
//
//}
