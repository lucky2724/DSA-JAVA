package PART_35VS_SW_Leetcode;

public class K0s_or_1s {
    public static void main(String[] args) {
        int arr[]={1,0,0,0,1};
        int n=arr.length;
        int cnt0=0;
        int cnt1=0;
        int ans=0;
        int k=2;
        int l=0;


        for(int r=0;r<n;r++){
            if(arr[r]==0){
                cnt0++;
            }else{
                cnt1++;
            }

            while(Math.min(cnt0,cnt1)>k){
                if(arr[l]==0){
                    cnt0--;
                }else{
                    cnt1--;
                }
                l++;
            }
            ans=Math.max(ans,r-l+1);
        }
    System.out.println(ans);

    }
    
}
