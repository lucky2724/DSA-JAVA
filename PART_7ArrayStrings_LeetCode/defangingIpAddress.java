package PART_7ArrayStrings_LeetCode;

public class defangingIpAddress {
    public static String soln3(String address){
        String ans="";
        for(int i=0;i<address.length();i++){
            char ch=address.charAt(i);
            if(ch=='.'){
                ans+="[.]";
            }else{
                ans+=ch;
            }
           
        }
        return ans;
       
    }
    public static void main(String[] args) {
        String s="1.1.1.1";
        System.out.println(soln3(s));
        
        
    }
    
}
