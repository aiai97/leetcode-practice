package org.fulfillrouter.leetcode.demo.heap;

import java.util.Comparator;
import java.util.PriorityQueue;

//https://leetcode.com/problems/find-median-from-data-stream/description/
public class FindMedianfromDataStream {
    public static void main(String[] args) {
        MedianFinder finder = new MedianFinder();
        finder.addNum(1);
        finder.addNum(2);
        System.out.println(finder.findMedian()); // 1.5
        finder.addNum(3);
        System.out.println(finder.findMedian()); // 2
    }


    static class MedianFinder {
        PriorityQueue<Integer> minHeap;
        PriorityQueue<Integer> maxHeap;
        public MedianFinder() {
            minHeap = new PriorityQueue();
            maxHeap = new PriorityQueue(Comparator.reverseOrder());
        }

        public void addNum(int num) {
            maxHeap.add(num);
            minHeap.add(maxHeap.remove());
            if(minHeap.size() - maxHeap.size() >= 2){
                maxHeap.add(minHeap.remove());
            }
        }

        public double findMedian() {
            if(minHeap.size() == maxHeap.size() ){ // failed: minHeap.size() >= maxHeap.size() + 1, it could be both 33 + 33
                double sum = minHeap.peek() + maxHeap.peek();
                return sum / 2;
            }
            return (double) minHeap.peek();
        }
    }
}


/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */



//better one
//class MedianFinder {
//    private PriorityQueue<Integer> minHeap = new PriorityQueue<>();
//    private PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());;
//
//    public void addNum(int num) {
//        maxHeap.add(num);
//        minHeap.add(maxHeap.remove());
//        if (minHeap.size() > maxHeap.size()) {
//            maxHeap.add(minHeap.remove());
//        }
//    }
//
//    public double findMedian() {
//        if (maxHeap.size() > minHeap.size()) {
//            return maxHeap.peek();
//        }
//
//        return (minHeap.peek() + maxHeap.peek()) / 2.0;
//    }
//}