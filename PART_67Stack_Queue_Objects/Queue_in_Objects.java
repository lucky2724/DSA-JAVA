package PART_67Stack_Queue_Objects;
import java.util.*;

class lucky{
    String name;
    int age;
    lucky(int age,String name){
        this.name=name;
        this.age=age;
      //  System.out.println("My  name is " +name+" and age is "+ age);
    }
}
public class Queue_in_Objects {
    public static void main(String[] args) {
        lucky l1=new lucky(18,"Lucky");
        lucky l2=new lucky(20,"Vasanth");
        lucky l3=new lucky(22,"Raghav");

        Queue<lucky>q=new LinkedList<>();

        q.add(l1);
        q.add(l2);
        q.add(l3);

        lucky temp=q.poll();
        lucky temp2=q.peek();

        System.out.println(temp.name+" "+temp.age);
        System.out.println(temp2.name+" "+temp2.age);
        
        System.out.println(q.size());
        System.out.println(q.isEmpty());

    }
    
}
