package PART_15HashMap;

import java.util.HashMap;

public class arrnumbersCount100 {
    public static void main(String[] args) {
        HashMap<Integer,Integer>hm=new HashMap<>();

        int arr[]={1,5,8,0,1,8,1,5,1};

        for(int i=0;i<arr.length;i++){
            int n=arr[i];
            if(hm.containsKey(n)){
                int prev=hm.get(n);
                hm.put(n,(prev+100));
            }else{
                hm.put(n,100);
            }
        }


        for(int Bow:hm.keySet()){
            System.out.println(Bow+" -> "+hm.get(Bow));
        }
    }
    
}
