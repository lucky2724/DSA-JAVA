package PART_59Queue_In_Java;
import java.util.*;
public class queueMethods {
    public static void main(String[] args) {
        Queue<String>q=new LinkedList<>();

        q.add("Hello guys");    
        q.add("Engineering");   //add elements in last 
        q.add("Badhithulu");
        q.add("lucky");
        q.poll();      //remove font element
        System.out.println(q.peek());   //watch first element
        System.out.println(q.poll());   //watch first element and the element remove also
        System.out.println(q);
        System.out.println(q.size());    //returns size of queue
        System.out.println(q.isEmpty());     //check empty or not      
        System.out.println(q.contains("Badhithulu"));       //Search element  

        for(String s:q){
            System.out.println(s);    //iterate queue  using for loop    
        }


        while(!q.isEmpty()){
            System.out.println(q.poll());   //iterate using while loop
        }
    
        System.out.println(q);

    }
}
