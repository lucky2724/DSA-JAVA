package PART_17HM_LeetcodePrbllms;
import java.util.*;
public class numberOfgoodPairsway3 {
    public static void main(String[] args) {
        int ans=0;
        int arr[]={1,2,2,1,1,3};
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int n=arr[i];

            hm.put(n,hm.getOrDefault(n,0)+1);
        }
        for(int boom:hm.keySet()){
            
            int val=hm.get(boom);
            ans+=val*(val-1)/2;
        }
        System.out.println(ans);
    }
    
}
