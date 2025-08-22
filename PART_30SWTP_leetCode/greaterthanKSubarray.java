package PART_30SWTP_leetCode;

public class greaterthanKSubarray {
    public static void main(String[] args) {
        int arr[]={1,2,3,1,4};
        int k=3;
        int threshold=6;
        int l=0;
        int ans=0;
        int n=arr.length;
        int temp=0;

        for(int r=0;r<n;r++){
            temp+=arr[r];

            if(r-l==k){
                temp-=arr[l];
                l++;
            }
            if(r-l+1==k){
                if(temp>=threshold){
                    ans+=1;
                }
            }
        }
        System.out.println(ans);
    }
    
}
