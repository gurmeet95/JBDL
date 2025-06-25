package org.Collection;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        Queue<Integer> q1=new PriorityQueue<>();
        q1.add(31);
        q1.add(13);
        q1.add(1);
        q1.add(23);
        q1.add(33);
        q1.add(38);
        System.out.println(q1); // first element is always smaller one.
        while (!q1.isEmpty()){
            System.out.println(q1.poll());
            // data will come in sorted order because q.poll return parent/smallest element.
        }
       // Queue<Integer> q1=new PriorityQueue<>(Comparator.reverseOrder());
        //will give data in descending order.



    }
}
