package PART_63Stack_LeetCode;

import java.util.Stack;

public class clear_digits {
    public static void main(String[] args) {
        String s = "abc4d";

        Stack<Character>st=new Stack<>();

        StringBuilder str=new StringBuilder();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(!Character.isDigit(ch)){
                st.push(ch);
            }else{
                st.pop();
            }
        }
         
        
        while(!st.isEmpty()){
            str.append(st.pop());
        }
        str.reverse();
        System.out.println(str.toString());
    }
    
}
