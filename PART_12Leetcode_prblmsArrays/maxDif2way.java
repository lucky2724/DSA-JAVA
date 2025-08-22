package PART_12Leetcode_prblmsArrays;

public class maxDif2way {
    public static int dif(int[] nums){
        int n=nums.length;
        int low=nums[0];
        int max=-1;
        for(int i=1;i<n;i++){
            int val=nums[i];
            if(low<val){
                max=Math.max(max,val-low);
            }
            low=Math.min(val,low);
           
        }
        return max;
    }
    public static void main(String[] args) {
        int[]s={7,1,5,4};
        System.out.println(dif(s));
        
        
    }
    
}
