package PART_16HM_Leetcode;

import java.util.HashMap;

public class stringsOnHashMap {
    public static void main(String[] args) {
        HashMap<String,Integer>hm=new HashMap<>();

        String []arr={"Hello","bolo","Hello","tata","bolo","bolo"};

        for(int i=0;i<arr.length;i++){
            String key=arr[i];

            hm.put(key,hm.getOrDefault(key,10)+1);//Built method

        }

        for(String Boom:hm.keySet()){
            System.out.println(Boom+" -> "+hm.get(Boom));
        }
    }
    
}
