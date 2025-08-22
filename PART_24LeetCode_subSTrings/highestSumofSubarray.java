package PART_24LeetCode_subSTrings;

public class highestSumofSubarray {
    public static void main(String[] args) {
        int arr[]={5,9,1,8,7};
        int ans=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                int temp=0;
                for(int k=i;k<=j;k++){
                    temp+=arr[k];
                    
                }
               
                ans=Math.max(temp,ans);
            }
        }
        System.out.println(ans);
    }
    
}
