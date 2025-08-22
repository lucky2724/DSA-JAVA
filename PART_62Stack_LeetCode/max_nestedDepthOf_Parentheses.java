package PART_62Stack_LeetCode;

import java.util.Stack;

public class max_nestedDepthOf_Parentheses {
    public static void main(String[] args) {
        String s = "(1)+((2))+(((3)))";
        Stack<Character>st=new Stack<>();

        int ans=0;
        for(int i=0;i<s.length();i++ ){
            char ch=s.charAt(i);
            if(ch=='('){
                st.push('(');
            }else if(ch==')'){
                st.pop();
            }
            ans=Math.max(ans,st.size());
        }
        System.out.println(ans);
    }
    
}
