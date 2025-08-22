package PART_29SWPT_LeetCode;

import java.util.Arrays;

public class arrayPartition {
    public static void main(String[] args) {
        int arr[]={6,2,6,5,1,2};
        Arrays.sort(arr);
        int ans=0;

        for(int i=0;i<arr.length;i+=2){
            ans+=arr[i];
        }
        System.out.println(ans);
        
    }
    
}

