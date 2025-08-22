package PART_24LeetCode_subSTrings;

public class length3Subarray {
    public static void main(String[] args) {
        int arr[]={5,9,1,8,7};
        int ans=0;
        int sl=3;
        for(int i=0;i<arr.length-sl+1;i++){
            int j=i+sl-1;
            int temp=0;
            for(int k=i;k<=j;k++){
                temp+=arr[k];
            }
            ans=Math.max(ans,temp);
        }
        System.out.println(ans);
    }
    
}
