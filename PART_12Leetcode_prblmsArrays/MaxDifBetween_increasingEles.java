package PART_12Leetcode_prblmsArrays;

public class MaxDifBetween_increasingEles {
    public static int differnce(int[] nums){
        int n=nums.length;
       
        int max=-1;

        for(int i=0;i<n-1;i++){
            for(int j=1;j<n;j++){
                if(nums[i]<nums[j]){
                    int temp=nums[j]-nums[i];
                    max=Math.max(max,temp);
                }
            }
        }
        return max;
       
    }
    public static void main(String[] args) {
        int s[]={7,1,5,4};
        System.out.println(differnce(s));

    }
    
}
