package PART_37VSSW_leetCodeee;

import java.util.HashMap;

public class fruits_Into_Baskets {
    public static void main(String[] args) {
        int arr[]={1,2,3,2,2};
        int n=arr.length;
        int l=0;
        int ans=0;
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int r=0;r<n;r++){
            if(!hm.containsKey(arr[r])){
                hm.put(arr[r],hm.getOrDefault(arr[r], 0)+1);
            }
            while(hm.size()>2){
                hm.put(arr[l],hm.get(arr[l])-1);
                if(hm.get(arr[l])==0){
                    hm.remove(arr[l]);
                }
                l++;
            }
          ans=Math.max(ans,r-l+1);
        }
        System.out.println(ans);
    }
    
}
