package PART_19HashSet;

import java.util.HashSet;

public class setMisMatch {
    public static void main(String[] args) {
        int[]idx=new int[2];
        int[] arr={1,1};
        HashSet<Integer>hs=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            if(!hs.contains(arr[i])){
                hs.add(arr[i]);
            }else{
                idx[0]=arr[i];
               
            }
        }
        for(int i=1;i<=arr.length;i++){
            if(!hs.contains(i)){
                idx[1]=i;
            }
        }
        System.out.println(idx[0]+","+idx[1]);

    }
    
}
