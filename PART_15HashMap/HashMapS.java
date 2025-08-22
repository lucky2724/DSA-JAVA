package PART_15HashMap;

import java.util.HashMap;

public class HashMapS {
    public static void main(String[] args) {
       HashMap<Integer,Integer>lucky=new HashMap<>();

       lucky.put(2,5);

       int prev=lucky.get(2);
       lucky.put(2,prev+1);

       lucky.put(7,8);


       int n=7;
       if(lucky.containsKey(7)){
        int prev1=lucky.get(n);
        lucky.put(n,prev1+1);
       }else{
        lucky.put(n,1);
       }


       

       lucky.containsKey(2);
       System.out.println(lucky.get(2));
       System.out.println(lucky);

       for(int boom:lucky.keySet()){
        System.out.println(boom+" "+ lucky.get(boom));
       }
        
    }
    
}
