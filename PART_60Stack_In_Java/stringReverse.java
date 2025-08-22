package PART_60Stack_In_Java;
import java.util.Stack;

public class stringReverse {
    public static void main(String[] args) {
        String s="Vignesh";

        Stack<Character>st=new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            st.push(ch);
           
        }
        System.out.println(st);

        StringBuilder str=new StringBuilder();

        while(!st.isEmpty()){
            str.append(st.pop());
        } 

        System.out.println(str.toString());
        
       
    }
    
}
