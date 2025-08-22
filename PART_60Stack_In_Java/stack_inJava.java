package PART_60Stack_In_Java;
import java.util.*;


public class stack_inJava {
    public static void main(String[] args) {
       Stack<Integer>st=new Stack<>();

       st.push(1);
       st.push(2);
       st.push(3);  //for adding elements
       st.push(4);
       st.push(5);

       st.pop();   //remove last elemnet
       System.out.println("view: "+st.peek());   //view last element
       System.out.println("remive and return element: "+st.pop());    //remove last element and return the elemnt
       System.out.println("size: "+st.size());   //size
       System.out.println("empty or not: "+st.isEmpty());  //empty or not

       System.out.println("stack: "+st);

       for(int i:st){
        System.out.println(i);   //iteratiion using for loop
       }

       while(!st.isEmpty()){
        System.out.println(st.pop());   //iteration using while loop
       }
    }
    
}
