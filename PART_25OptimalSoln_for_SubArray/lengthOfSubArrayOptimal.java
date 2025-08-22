package PART_25OptimalSoln_for_SubArray;

public class lengthOfSubArrayOptimal {
    public static void main(String[] args) {
        int arr[]={5,9,1,8,7};
        int l=0;
        int temp=0;
        int ans=0;
        int n=arr.length;
        int sl=3;

        for(int r=0;r<n;r++){
            temp+=arr[r];
            if(r-l==sl){
                temp-=arr[l];
                l++;
            }
            if(r-l+1==sl){
                ans=Math.max(temp,ans);
            }
           
        }
        System.out.println(ans);
        
    }
    
}
