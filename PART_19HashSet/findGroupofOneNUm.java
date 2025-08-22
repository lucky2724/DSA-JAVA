package PART_19HashSet;

import java.util.HashSet;

public class findGroupofOneNUm {
    public static void main(String[] args) {
        HashSet<Integer>hs=new HashSet<>();
        int arr[]={1,2,3,2,1,2,3,3,4,3};
        for(int i=0;i<arr.length;i++){
            hs.add(arr[i]);
          
            
        }
        System.out.println(hs);
        System.out.println(hs.contains(4));//true
        
    }
    
}
