package PART_18HM_LeetCodePrblms;

public class TwoSum_1 {
    public static void main(String[] args) {
        int arr[]={1,2,3,8,5,15};
        int target=13;
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println(i+","+j);
                    break;
                }
            }
        }
    }
    
}
