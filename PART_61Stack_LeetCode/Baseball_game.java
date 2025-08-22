package PART_61Stack_LeetCode;

import java.util.Stack;

public class Baseball_game {
    public static void main(String[] args) {
        String arr[]={"5","2","C","D","+"};

        Stack<Integer>st=new Stack<>();
        
        
        for(int i=0;i<arr.length;i++){
            if(arr[i].equals("C")){
                st.pop();
            }else if(arr[i].equals("D")){
                st.push(st.peek()*2);
            }else if(arr[i].equals("+")){
                int p1=st.pop();
                int p2=st.peek();
                int add=p1+p2;
                st.push(p1);
                st.push(add);
            }else{
                st.push(Integer.valueOf(arr[i]));
            }
        }

        System.out.println(st);

        int sum=0;
        while(!st.isEmpty()){
            sum+=st.pop();
        }

        System.out.println(sum);
       
    }
    
}
