package PART_40SWTP_LeetCodeeee;

public class countNumOf_niceSubArrays {
    
    public static int atMostK(int arr[],int k){
        int n=arr.length;
        int temp=0;
        int l=0;
        int ans=0;

        for(int r=0;r<n;r++){
            if(arr[r]%2!=0){
                temp++;
            }

            while (temp>k){
                if(arr[l]%2!=0){
                    temp--;
                }
                l++;
            }
            ans+=r-l+1;
        }
        return ans;
    }
   
    public static void main(String[] args) {
        int nums[]={1,1,2,1,1};
        int k=3;
        int finalAns=atMostK(nums,k)-atMostK(nums,k-1);
        System.out.println(finalAns);
        
    }
}
    
    

