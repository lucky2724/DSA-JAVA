package PART_17HM_LeetcodePrbllms;


public class numberOfgoodPairs {
    public static int soln2(int[] nums){
        int ans=0;
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]==nums[j]){
                    ans+=1;
                }
            }
        }
        System.out.println(ans);
        return ans;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,1,1,3};
        soln2(arr);
        
    }
    
}
