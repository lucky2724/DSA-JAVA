package PART_29SWPT_LeetCode;

import java.util.Arrays;

public class minCostOf_buyCandies {
    public static void main(String[] args) {
        int arr[]={6,5,7,9,2,2};
        Arrays.sort(arr);
        int took=0;
        int ans=0;
        for(int i=arr.length-1;i>=0;i--){
            if(took==2){
                took=0;
            }else{
                ans+=arr[i];
                took++;
            }
        }
        System.out.println(ans);
    }
    
}
