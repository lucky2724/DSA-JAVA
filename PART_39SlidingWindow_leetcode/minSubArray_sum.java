package PART_39SlidingWindow_leetcode;

public class minSubArray_sum {
    public static void main(String[] args) {
        int arr[]={2,3,1,2,4,3};
        int n=arr.length;
        int target=7;
        int ans=Integer.MAX_VALUE;
        int temp=0;
        int l=0;

        for(int r=0;r<n;r++){
            temp+=arr[r];

            while(temp>=target){
                ans=Math.min(ans,r-l+1);
                temp-=arr[l];
                l++;
            }
        }
        if(ans==Integer.MAX_VALUE){
            ans=0;
        }else{
            System.out.println(ans);
        }
    }
    
}
