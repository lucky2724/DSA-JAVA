package PART_28SWTP_Leetcode;

public class minDif_bwHigestandLowestScores {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,8};
        int k=3;
        int n=arr.length;
        int l=0;
        int ans=Integer.MAX_VALUE;

        for(int r=0;r<n;r++){
            if(r-l==k){
                l++;
            }

            if(r-l+1==k){
                int temp=arr[r]-arr[l];
                ans=Math.min(ans,temp);
            }
        }
        System.out.println(ans);
    
    }
    
}
