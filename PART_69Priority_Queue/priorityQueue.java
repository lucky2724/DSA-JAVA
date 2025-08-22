package PART_69Priority_Queue;

import java.util.*;
public class priorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer>pq=new PriorityQueue<>();   //returns minimum element
        pq.add(30);
        pq.add(20);    //O(logn) ==>TC  for adding
        pq.add(10);
        pq.add(60);
        pq.add(50);
        pq.add(40);

        System.out.println(pq.poll());   //O(logn) ==>TC  for removing
        System.out.println(pq.peek());  //O(1)   ==>TC    for view
        System.out.println(pq);
    }
    
}
