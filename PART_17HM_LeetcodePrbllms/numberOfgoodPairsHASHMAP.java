package PART_17HM_LeetcodePrbllms;


import java.util.*;
public class numberOfgoodPairsHASHMAP {
    public static void main(String[] args) {
        int arr[]={1,2,1,1,1};
        int ans=0;
        HashMap<Integer,Integer>hm=new HashMap<>();

        for(int i=0;i<arr.length;i++){
            if(hm.containsKey(arr[i])){
                ans+=hm.get(arr[i]);
                hm.put(arr[i],hm.get(arr[i]+1));
            }else{
                hm.put(arr[i],1);
            }
        }
        System.out.println(ans);
    }
}
