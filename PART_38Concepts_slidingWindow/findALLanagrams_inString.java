package PART_38Concepts_slidingWindow;


import java.util.ArrayList;
import java.util.HashMap;

public class findALLanagrams_inString {
    public static boolean anagram(HashMap<Character,Integer>hm1,HashMap<Character,Integer>hm2){
      if(hm1.size()!=hm2.size()){
        return false;
      }
      for(char key:hm1.keySet()){
        if(!hm2.containsKey(key)){
            return false;
        }

        int a=hm1.get(key);
        int b=hm2.get(key);
        if(a!=b){
            return false;
        }
      }
      return true;

    }
    public static void main(String[] args) {
        String s="cbaebabacd";
        String p="abc";

        
        
        HashMap<Character,Integer>hm1=new HashMap<>();

        HashMap<Character,Integer>hm2=new HashMap<>();

        for(int i=0;i<p.length();i++){
            char ch=s.charAt(i);
            hm2.put(ch,hm2.getOrDefault(ch,0)+1);
        }

        ArrayList<Integer>arr=new ArrayList<>();

        int k=p.length();
        int l=0;
        int n=s.length();
       

        for(int r=0;r<n;r++){
            char ch=s.charAt(r);
            hm1.put(ch,hm1.getOrDefault(ch, 0)+1);

            if(r-l==k){
                char chl=s.charAt(l);
                hm1.put(chl,hm1.get(chl)-1);
                if(hm1.get(chl)==0){
                    hm1.remove(chl);
                }
                l++;
            }
            if(r-l+1==k){
                boolean valid=anagram(hm1,hm2);
                if(valid){
                    arr.add(l);
                }
            }
            
        }
        System.out.println(arr);

        
        
    }
    
}
