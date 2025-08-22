package PART_18HM_LeetCodePrblms;

import java.util.HashMap;

public class Two_sum_HashMap {
    public static void main(String[] args) {
        int nums[]={1,2,5,3,8};
        int target=13;
        int arr[]=new int[2];

        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(hm.containsKey(target-nums[i])){
                arr[0]=hm.get(target-nums[i]);
                arr[1]=i;
            }else{
                hm.put(nums[i],i);
            }
        }
        System.out.println(arr[0]+","+arr[1]);
    }
    
}
