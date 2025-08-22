package PART_59Queue_In_Java;

import java.util.*;

public class queueIn {
    public static void main(String[] args) {
        Queue<String>q=new LinkedList<>();
        q.add("Engineering");
        q.add("Animuthyam");
        q.poll(); //remove index at 0
        
        System.out.println(q);
            
      
    }
    
}
