package PART_38Concepts_slidingWindow;

import java.util.HashMap;


public class HashMapasParameter_function {
    public static boolean fun(HashMap<Integer,Integer>hm,HashMap<Integer,Integer>hm2 ){
        System.out.println(hm);
        System.out.println(hm2);
        System.out.println(hm.get(32)==hm.get(34));
        
        if(hm.size()!=hm2.size()){
            return false;
        }
        for(int key:hm.keySet()){
            if(!hm2.containsKey(key)){
                return false;
            }
            int a=hm.get(key);
            int b=hm2.get(key);
            if(a!=b){
                return false;
            }
        }
        return true;

}
    public static void main(String[] args) {
        HashMap<Integer,Integer>lucky=new HashMap<>();
        lucky.put(3,2);
        lucky.put(34,210);
        lucky.put(32,210);  //-127  to  +127  true otherwise false executed

        HashMap<Integer,Integer>lucky2=new HashMap<>();
        lucky2.put(3,2);
        lucky2.put(34,210);
        lucky2.put(32,210);

        System.out.println(fun(lucky,lucky2));
    }
    
}
