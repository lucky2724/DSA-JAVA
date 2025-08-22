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
public class stack_In_Objects {
    public static void main(String[] args) {
        lucky l1=new lucky(18,"Lucky");
        lucky l2=new lucky(20,"Vasanth");
        lucky l3=new lucky(22,"Raghav");

        Stack<lucky>st=new Stack<>();

        st.push(l1);
        st.push(l2);
        st.push(l3);

        lucky temp=st.pop();

        System.out.println(temp.age+" "+temp.name);
        System.out.println(st.size());
        System.out.println(st.isEmpty());

        
        
    }
    
}
