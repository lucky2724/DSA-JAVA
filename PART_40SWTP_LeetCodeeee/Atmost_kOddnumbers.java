package PART_40SWTP_LeetCodeeee;

public class Atmost_kOddnumbers {
    public static void main(String[] args) {
        int arr[]={1,2,4,3,8};
        int k=1;
        int l=0;
        int ans=0;
        int temp=0;
        int n=arr.length;

        for(int r=0;r<n;r++){
           if(arr[r]%2!=0){
            temp++;
           }

            while(temp>k){
                if(arr[l]%2!=0){
                    temp--;
                }
                l++;
            }
            ans+=r-l+1;
           
        }
        System.out.println(ans);
        

    }
    
}
