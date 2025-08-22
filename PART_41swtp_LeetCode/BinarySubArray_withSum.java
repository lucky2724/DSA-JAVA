package PART_41swtp_LeetCode;

public class BinarySubArray_withSum {
    public static int atMostg(int arr[],int goal){
        if(goal<0){
            return 0;
        }
        int temp=0;
        int ans=0;
        int l=0;
        int n=arr.length;

        for(int r=0;r<n;r++){
            if(arr[r]==1){
                temp++;
            }

             while(temp>goal){
                if(arr[l]==1){
                    temp--;
                }
                l++;
             }
             ans+=r-l+1;
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[]={1,0,1,0,1};
        int goal=2;
        int finalAns=atMostg(arr, goal)-atMostg(arr, goal-1);
        System.err.println(finalAns);

    }
    
}
