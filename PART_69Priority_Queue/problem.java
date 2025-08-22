package PART_69Priority_Queue;
import java.util.*;
public class problem {
    public static void main(String[] args) {
       PriorityQueue<Integer>pq=new PriorityQueue<>();
       pq.add(2);
       pq.add(10);
       pq.add(5);
       
       int addBalls[]={3,1,8};

       for(int i=0;i<addBalls.length;i++){

        if(pq.add(addBalls[i])){
            System.out.println( "Chicha removed "+pq.poll());
        }
       }

       System.out.println(pq);
       
    }
    
}
