package PART_60Stack_In_Java;

import java.util.Stack;

public class stackIn_String {
    public static void main(String[] args) {
        Stack<String>st=new Stack<>();

        st.push("apple");
        st.push("banana");
        st.push("cherry");
        st.push("dog");
        st.push("elephant");
        st.push("fish");
        st.push("goat");
        st.push("HashMap");

        System.out.println(st);
        System.out.println(st.peek());
        System.out.println(st.pop());
        System.out.println(st.size());
        

        System.out.println(st);

        for(String stt:st){
            System.out.println(stt);
        }

        while(!st.isEmpty()){
            System.out.print(st.pop()+" ");
        }
        System.err.println();
        System.out.println(st.isEmpty());


    }
    
}
