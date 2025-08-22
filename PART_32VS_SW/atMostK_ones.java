package PART_32VS_SW;

public class atMostK_ones {
    public static void main(String[] args) {
        int arr[]={0,1,2,1,1,6,7,1,0,1};
        int n=arr.length;
        int temp=0;
        int ans=0;
        int k=2;
        int l=0;

        for(int r=0;r<n;r++){
            if(arr[r]==1){
                temp++;
            }

            while(temp>k){
                if(arr[l]==1){
                    temp--;
                }
                l++;
            }
            ans=Math.max(ans,r-l+1);
        }
        System.out.println(ans);
    }
    
    
}
