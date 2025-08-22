package PART_68DeQueue;
import java.util.*;
public class dequeue {
    public static void main(String[] args) {
        Deque<Integer>dq=new LinkedList<>();

        dq.addFirst(1);    //adding first
        dq.addFirst(6);

        dq.addLast(20);   //adding last
        dq.addLast(25);

        System.out.println(dq.pollLast());  //remove last element
        System.out.println(dq.peekFirst());  //returns first element
        System.out.println(dq.peekLast());   ////returns lastElement

        System.out.println(dq.size());
        System.out.println(dq.isEmpty());

        System.out.println(dq);
    }
    
}
