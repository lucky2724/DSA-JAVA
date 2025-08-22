package PART_18HM_LeetCodePrblms;

import java.util.HashMap;

public class DecodeTheMessage {
    public static void main(String[] args) {
        HashMap<Character,Character>hm=new HashMap<>();

        String key="the quick brown fox jumps over the lazy dog";
        String message="vkbs bs t suepuv";
        
        int temp=97;
        for(int i=0;i<key.length();i++){
            char ch=key.charAt(i);
            if(ch!=' '&& !hm.containsKey(ch)){
                hm.put(ch,(char)temp);
                temp++;
            }
        }

        String ans="";
        for(int i=0;i<message.length();i++){
            char ch=message.charAt(i);
            if(ch!=' '){
                char val=hm.get(ch);
                ans+=val;
            }else{
                ans+=' ';
            }
        }

        System.out.println(ans);
       
        
    }
    
}
