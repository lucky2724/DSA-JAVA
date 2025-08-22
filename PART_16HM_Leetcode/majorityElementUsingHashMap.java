package PART_16HM_Leetcode;

import java.util.HashMap;

public class majorityElementUsingHashMap {
    public static int soln(int[] nums){
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int val=nums[i];
            hm.put(val,hm.getOrDefault(val, 0)+1);
        }

        int ans=0;
        int n=nums.length/2;
        for(int boom:hm.keySet()){
            int value=hm.get(boom);
            if(value>n){
                ans=boom;
                break;
            }
        }
        System.out.println(ans);
        return ans;
        
    }    
    public static void main(String[] args) {
        
        int arr[]={3,2,3};
        soln(arr);
        
        
    }
    
}
