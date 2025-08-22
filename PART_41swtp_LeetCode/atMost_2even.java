package PART_41swtp_LeetCode;

public class atMost_2even {
    public static void main(String[] args) {
        int arr[]={2,3,6,8};
        int n=arr.length;
        int l=0;
        int ans=0;
        int temp=0;
        int k=2;

        for(int r=0;r<n;r++){
            if(arr[r]%2==0){
                temp++;
            }

            while(temp>k){
                if(arr[l]%2==0){
                    temp--;
                }
                l++;
            }
           
            ans+=r-l+1;
        }
        System.out.println(ans);
    }
    
}
