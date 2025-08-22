package PART_31VaribleSize_SlidingWindow;

public class sumOfMaxSubarry {
    public static void main(String[] args) {
        int arr[]={1,8,3,7,5,6};
        int n=arr.length;
        int temp=0;
        int ans=0;
        int l=0;

        for(int r=0;r<n;r++){
            temp+=arr[r];

            if(r-l==3){
                temp-=arr[l];
                l++;
            }

            if(r-l+1==3){
               // System.out.println(ans);
                ans=Math.max(ans,temp);
            }
        }
        System.out.println("MAx subArray sum: "+ans);
    }
    
}
