package PART_42SW_HardLeetCode_Prblm;

import java.util.HashMap;

public class subArrayWith_kIntegers {
    public static int atmostK(int arr[],int k){
        HashMap<Integer,Integer>hm=new HashMap<>();
        int ans=0;
        int l=0;
        int n=arr.length;

        for(int r=0;r<n;r++){
            hm.put(arr[r],hm.getOrDefault(arr[r], 0)+1);

            while(hm.size()>k){
                hm.put(arr[l],hm.get(arr[l])-1);
                if(hm.get(arr[l])==0){
                    hm.remove(arr[l]);
                }
                l++;
            }
            ans+=r-l+1;
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[]={1,2,1,2,3};
        int k=2;

        int finalAns=atmostK(arr, k)-atmostK(arr, k-1);
        System.out.println(finalAns);

        
    }
    
}
