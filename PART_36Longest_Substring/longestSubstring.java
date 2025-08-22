package PART_36Longest_Substring;


import java.util.HashSet;

public class longestSubstring {
    public static void main(String[] args) {
        String s="abcabcbb";
        int n=s.length();
        int ans=0;
        int l=0;
        HashSet<Character>hs=new HashSet<>();
        for(int r=0;r<n;r++){
            char ch=s.charAt(r);
            if(!hs.contains(ch)){
                hs.add(ch);
            }else{
                while(hs.contains(ch)){
                    hs.remove(s.charAt(l));
                    l++;
                }
                hs.add(ch);
            }
            ans=Math.max(ans,r-l+1);
        }   
        System.out.println(ans);
    }
    
}
